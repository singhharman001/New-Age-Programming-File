;; Experiment 23: Exception Handling and Error Management in Clojure

(println "===== EXCEPTION HANDLING IN CLOJURE =====")

;; 1. Handling ArithmeticException

(println "\n===== 1. ARITHMETIC EXCEPTION =====")

(try
  (println "Result:" (/ 10 0))

  (catch ArithmeticException e
    (println "Caught ArithmeticException:" (.getMessage e)))

  (finally
    (println "Arithmetic exception handling completed.")))


;; 2. Handling NullPointerException

(println "\n===== 2. NULL POINTER EXCEPTION =====")

(try
  (let [value nil]
    (.length ^String value))

  (catch NullPointerException e
    (println "Caught NullPointerException:" (.getMessage e)))

  (finally
    (println "Null pointer exception handling completed.")))


;; 3. Custom Exception using ex-info

(println "\n===== 3. CUSTOM EXCEPTION =====")

(defn check-age [age]
  (if (< age 18)
    (throw (ex-info "Age must be 18 or above."
                    {:age age
                     :error "Invalid Age"}))
    (str "Eligible. Age: " age)))

(try
  (println (check-age 16))

  (catch clojure.lang.ExceptionInfo e
    (println "Caught Custom Exception:" (ex-message e))
    (println "Exception Data:" (ex-data e))))


;; 4. Function that deliberately throws an exception

(println "\n===== 4. DELIBERATE EXCEPTION =====")

(defn risky-operation []
  (throw (ex-info "Operation failed deliberately."
                  {:operation "Database Connection"
                   :status "Failed"
                   :code 500})))

(try
  (risky-operation)

  (catch clojure.lang.ExceptionInfo e
    (println "Recovered from Exception:" (ex-message e))
    (println "Recovery Data:" (ex-data e))
    (println "Program recovered successfully.")))


;; 5. Graceful Recovery

(println "\n===== 5. GRACEFUL RECOVERY =====")

(try
  (println "Starting operation...")
  (throw (Exception. "Something went wrong."))

  (catch Exception e
    (println "Error Handled:" (.getMessage e))
    (println "Continuing program execution..."))

  (finally
    (println "Cleanup completed.")))

(println "\n===== EXPERIMENT 23 COMPLETED SUCCESSFULLY =====")