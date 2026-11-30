
(ns Main)

;; ==========================================
;; 1. LIST OPERATIONS
;; ==========================================

(println "===== LIST OPERATIONS =====")

(def my-list '(10 20 30 40))

(println "Original List:" my-list)
(println "First Element:" (first my-list))
(println "Rest of List:" (rest my-list))

(def new-list (conj my-list 5))

(println "After conj:" new-list)
(println "Original List (Unchanged):" my-list)


;; ==========================================
;; 2. VECTOR OPERATIONS
;; ==========================================

(println "\n===== VECTOR OPERATIONS =====")

(def my-vector [10 20 30 40])

(println "Original Vector:" my-vector)

(def new-vector (conj my-vector 50))

(println "After conj:" new-vector)
(println "Element at Index 2:" (get my-vector 2))
(println "Count:" (count my-vector))
(println "Original Vector (Unchanged):" my-vector)


;; ==========================================
;; 3. MAP OPERATIONS
;; ==========================================

(println "\n===== MAP OPERATIONS =====")

(def my-map {:name "Sarthak" :age 21 :course "Clojure"})

(println "Original Map:" my-map)

(def updated-map (assoc my-map :age 22))

(println "After assoc:" updated-map)

(def removed-map (dissoc my-map :age))

(println "After dissoc:" removed-map)
(println "Get Name:" (get my-map :name))
(println "Original Map (Unchanged):" my-map)


;; ==========================================
;; 4. SET OPERATIONS
;; ==========================================

(println "\n===== SET OPERATIONS =====")

(def my-set #{10 20 30 40})

(println "Original Set:" my-set)

(def new-set (conj my-set 50))

(println "After conj:" new-set)

(def removed-set (disj my-set 20))

(println "After disj:" removed-set)

(println "Contains 30:" (contains? my-set 30))
(println "Original Set (Unchanged):" my-set)


;; ==========================================
;; END OF PROGRAM
;; ==========================================

(println "\nAll four immutable data structures demonstrated successfully!")
