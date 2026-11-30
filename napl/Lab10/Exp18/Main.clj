;; Experiment 18: Sequence Transformations
;; map, filter, reduce, take, drop and threading macros

(println "===== EXPERIMENT 18: SEQUENCE TRANSFORMATIONS =====")

;; Collection 1: Vector
(def numbers [1 2 3 4 5 6 7 8 9 10])

(println "\n===== COLLECTION 1: VECTOR =====")
(println "Original Vector:" numbers)

;; 1. MAP - Square each element
(println "Map (Square):"
         (map #(* % %) numbers))

;; 2. FILTER - Select even numbers
(println "Filter (Even Numbers):"
         (filter even? numbers))

;; 3. REDUCE - Calculate sum
(println "Reduce (Sum):"
         (reduce + numbers))

;; 4. TAKE - Take first five elements
(println "Take First 5:"
         (take 5 numbers))

;; 5. DROP - Drop first five elements
(println "Drop First 5:"
         (drop 5 numbers))


;; Collection 2: List
(def marks '(45 60 75 80 90 95))

(println "\n===== COLLECTION 2: LIST =====")
(println "Original List:" marks)

;; MAP
(println "Map (Add 5):"
         (map #(+ % 5) marks))

;; FILTER
(println "Filter (Marks >= 75):"
         (filter #(>= % 75) marks))

;; REDUCE
(println "Reduce (Maximum Marks):"
         (reduce max marks))

;; TAKE
(println "Take First 3:"
         (take 3 marks))

;; DROP
(println "Drop First 3:"
         (drop 3 marks))


;; THREADING MACRO ->>
(println "\n===== THREADING MACRO =====")

(def result
  (->> numbers
       (map #(* % %))
       (filter even?)
       (take 3)
       (reduce +)))

(println "Threading Result:" result)


;; THREADING MACRO ->
(def result2
  (-> numbers
      (conj 11)
      (count)))

(println "Second Threading Result:" result2)

(println "\n===== EXPERIMENT 18 COMPLETED SUCCESSFULLY =====")