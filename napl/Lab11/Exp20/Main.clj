;; Experiment 20: Java Interoperability in Clojure

(println "===== JAVA INTEROPERABILITY IN CLOJURE =====")

;; 1. Calling Java Static Methods

(println "\n===== 1. JAVA STATIC METHODS =====")

(println "Absolute Value:" (Math/abs -50))
(println "Current Time Milliseconds:" (System/currentTimeMillis))
(println "Parsed Integer:" (Integer/parseInt "100"))


;; 2. Creating Java Objects

(println "\n===== 2. CREATING JAVA OBJECTS =====")

(def java-list (new java.util.ArrayList))

(.add java-list "Apple")
(.add java-list "Banana")
(.add java-list "Mango")

(println "Java ArrayList:" java-list)
(println "List Size:" (.size java-list))


(def java-map (new java.util.HashMap))

(.put java-map "Name" "Harman")
(.put java-map "Course" "CSE")
(.put java-map "City" "Delhi")

(println "Java HashMap:" java-map)
(println "Map Value:" (.get java-map "Name"))
(println "Map Contains City:" (.containsKey java-map "City"))


;; 3. Invoking Instance Methods

(println "\n===== 3. INSTANCE METHODS =====")

(println "First Element:" (.get java-list 0))

(.remove java-list "Banana")

(println "After Removing Banana:" java-list)
(println "Updated List Size:" (.size java-list))


;; 4. Converting Java Collections to Clojure Collections

(println "\n===== 4. JAVA TO CLOJURE CONVERSION =====")

(def clojure-vector (vec java-list))
(def clojure-map (into {} java-map))

(println "Java List to Clojure Vector:" clojure-vector)
(println "Java Map to Clojure Map:" clojure-map)


;; 5. Converting Clojure Collections to Java Collections

(println "\n===== 5. CLOJURE TO JAVA CONVERSION =====")

(def my-vector [10 20 30 40])
(def converted-list (java.util.ArrayList. my-vector))

(def my-map {:age 22 :year 2026})
(def converted-map (java.util.HashMap. my-map))

(println "Clojure Vector to Java ArrayList:" converted-list)
(println "Clojure Map to Java HashMap:" converted-map)

(println "\n===== EXPERIMENT 20 COMPLETED SUCCESSFULLY =====")