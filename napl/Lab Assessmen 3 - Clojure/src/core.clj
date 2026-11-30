
(ns core
  (:require [ring.adapter.jetty :as jetty]
            [ring.util.response :as response]
            [cheshire.core :as json]
            [clojure.string :as str])
  (:import [java.sql DriverManager]))

;; --------------------------------
;; 1. DATABASE CONNECTION
;; --------------------------------

(def db-url "jdbc:sqlite:students.db")

(defn get-connection []
  (DriverManager/getConnection db-url))

;; --------------------------------
;; 2. CREATE DATABASE TABLE
;; --------------------------------

(defn create-table! []
  (try
    (with-open [conn (get-connection)
                stmt (.createStatement conn)]
      (.execute stmt
                "CREATE TABLE IF NOT EXISTS students
         (id INTEGER PRIMARY KEY AUTOINCREMENT,
          name TEXT NOT NULL,
          marks INTEGER NOT NULL)")
      (println "Database table ready!"))
    (catch Exception e
      (println "Database error:" (.getMessage e)))))

;; --------------------------------
;; 3. INSERT STUDENT INTO DATABASE
;; --------------------------------

(defn insert-student! [name marks]
  (try
    (with-open [conn (get-connection)
                stmt (.prepareStatement conn
                                        "INSERT INTO students (name, marks) VALUES (?, ?)")]
      (.setString stmt 1 name)
      (.setInt stmt 2 (int marks))
      (.executeUpdate stmt)
      {:success true :message "Student added successfully"})
    (catch Exception e
      {:success false :error (.getMessage e)})))

;; --------------------------------
;; 4. READ STUDENTS FROM DATABASE
;; --------------------------------

(defn get-all-students []
  (try
    (with-open [conn (get-connection)
                stmt (.createStatement conn)
                rs (.executeQuery stmt
                                  "SELECT * FROM students")]
      (loop [students []]
        (if (.next rs)
          (recur
           (conj students
                 {:id (.getInt rs "id")
                  :name (.getString rs "name")
                  :marks (.getInt rs "marks")}))
          students)))
    (catch Exception e
      (println "Read error:" (.getMessage e))
      [])))

;; --------------------------------
;; 5. SAMPLE DATASET
;; --------------------------------

(def sample-data
  [{:name "Aarav" :marks 85}
   {:name "Diya" :marks 92}
   {:name "Rohan" :marks 65}
   {:name "Ananya" :marks 78}
   {:name "Kabir" :marks 55}])

;; --------------------------------
;; 6. MAP - ADD GRADES
;; --------------------------------

(defn add-grades [students]
  (map
   (fn [student]
     (assoc student :grade
            (cond
              (>= (:marks student) 90) "A"
              (>= (:marks student) 75) "B"
              (>= (:marks student) 60) "C"
              :else "D")))
   students))

;; --------------------------------
;; 7. FILTER - SELECT PASSING STUDENTS
;; --------------------------------

(defn filter-passing [students]
  (filter
   (fn [student]
     (>= (:marks student) 75))
   students))

;; --------------------------------
;; 8. REDUCE - CALCULATE TOTAL MARKS
;; --------------------------------

(defn calculate-total [students]
  (reduce
   (fn [total student]
     (+ total (:marks student)))
   0
   students))

;; --------------------------------
;; 9. PROCESS DATASET
;; --------------------------------

(defn process-data []
  (let [students (get-all-students)
        graded (vec (add-grades students))
        passing (vec (filter-passing graded))
        total (calculate-total graded)]
    {:students graded
     :passing passing
     :total-marks total
     :average (if (seq graded)
                (/ (double total) (count graded))
                0.0)
     :total-students (count graded)}))
;; --------------------------------
;; 10. JSON RESPONSE
;; --------------------------------

(defn json-response [data status]
  (-> (response/response (json/generate-string data))
      (response/content-type "application/json")
      (response/status status)))

;; --------------------------------
;; 11. RING HTTP HANDLER
;; --------------------------------

(defn app [request]
  (let [uri (:uri request)
        method (:request-method request)]
    (try
      (cond

        (and (= uri "/api/students")
             (= method :get))
        (json-response (get-all-students) 200)

        (and (= uri "/api/summary")
             (= method :get))
        (json-response (process-data) 200)

        (and (= uri "/api/students")
             (= method :post))
        (let [data (json/parse-string
                    (slurp (:body request)) true)
              name (:name data)
              marks (:marks data)]
          (if (and (string? name)
                   (not (str/blank? name))
                   (integer? marks)
                   (<= 0 marks 100))
            (let [result (insert-student! name marks)]
              (json-response result
                             (if (:success result) 201 500)))
            (json-response
             {:error "Provide a name and integer marks from 0 to 100"}
             400)))

        :else
        (json-response {:error "Endpoint not found"} 404))

      (catch Exception e
        (json-response
         {:error (.getMessage e)}
         500)))))

;; --------------------------------
;; 12. START RING SERVER
;; --------------------------------

(defonce server (atom nil))

(defn start-server! []
  (create-table!)
  (when @server
    (.stop @server))
  (reset! server
          (jetty/run-jetty app
                           {:port 3000 :join? false}))
  (println "Server running at http://localhost:3000")
  (println "Students: http://localhost:3000/api/students")
  (println "Summary: http://localhost:3000/api/summary"))

(defn stop-server! []
  (when @server
    (.stop @server)
    (reset! server nil)
    (println "Server stopped")))

(defn -main [& args]
  (start-server!))
