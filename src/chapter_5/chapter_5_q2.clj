(ns chapter-5.chapter-5-q2)

;;
;; Solution 1
;;

(defn print-binary [num]
  (if (or (>= num 1) (<= num 0))
    "ERROR"
    (loop [binary "."
           num num]
      (if (pos? num)
        (if (>= (count binary) 32)
          "ERROR"
          (let [r (* num 2)]
            (if (>= r 1)
              (recur (str binary 1)
                     (dec r))
              (recur (str binary 0)
                     r))))
        binary))))

;;
;; Solution 2
;;

(defn print-binary-2 [num]
  (if (or (<= num 0) (>= num 1))
    "ERROR"
    (loop [frac 0.5
           binary "."
           num num]
      (if (pos? num)
        (cond
          (> (count binary) 32) "ERROR"
          (>= num frac) (recur (/ frac 2)
                               (str binary "1")
                               (- num frac))
          :else (recur (/ frac 2)
                       (str binary "0")
                       num))
        binary))))
