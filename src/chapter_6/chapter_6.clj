(ns chapter-6.chapter-6)

;; Generating a List of Primes: The Sieve of Eratosthenes

(defn get-next-prime [flags prime]
  (first
   (filter
    #(not (nil? %))
    (drop (inc prime) flags))))

(defn cross-off [flags prime]
  ;; the multiplier is needed to skip even numbers since they have already been crossed out when the prime number = 2
  (let [multiplier (if (= prime 2) 1 2)]
    (reduce
     (fn [flags num] (assoc flags num nil))
     flags
     (range (* prime prime) (count flags) (* prime multiplier)))))

(defn sieve-of-eratosthenes [maxx]
  (loop [flags (vec (concat [nil nil] (range 2 (inc maxx))))
         prime 2]
    (if (<= prime (Math/sqrt maxx))
      (recur (cross-off flags prime)
             (get-next-prime flags prime))
      (filter #(not (nil? %)) flags))))

(comment
  (sieve-of-eratosthenes 40) ;; => (2 3 5 7 11 13 17 19 23 29 31 37)
  )
