(ns chapter-5.chapter-5-q4)

(defn get-next [n]
  {:pre [(pos? n)]}
  (let [c0 (first
            (filter #(bit-test n %)
                    (range)))
        c1 (first
            (filter #(not (bit-test n (+ c0 %)))
                    (range)))
        p (+ c0 c1)]
    (if (or (= p 0) (= p 31))
      -1
      (as-> n n
        (bit-or n (bit-shift-left 1 p)) ;; flip rightmost non-trailing zero
        (bit-and n (bit-not (dec (bit-shift-left 1 p)))) ;; clear all bits to the right of p
        (bit-or n (dec (bit-shift-left 1 (dec c1)))))))) ;; insert (c1 - 1) ones on the right

(defn get-prev [n]
  {:pre [(pos? n)]}
  (let [c1 (first
            (filter #(not (bit-test n %))
                    (range)))
        c0 (first
            (filter #(bit-test n (+ c1 %))
                    (range)))
        p (+ c0 c1)]
    (if (zero? (bit-shift-right n c1))
      -1
      (as-> n n
        ;; clear from bit p onwards
        (bit-and n
                 (bit-shift-left
                  (bit-not 0)
                  (inc p)))
        (bit-or n
                (bit-shift-left ;; shift 1s left
                 (dec ;; c1 1s on the right
                  (bit-shift-left 1 (inc c1))) ;; mask
                 (dec c0)))))))

(defn get-next-arith [n]
  {:pre [(pos? n)]}
  (let [c0 (first
            (filter #(bit-test n %)
                    (range)))
        c1 (first
            (filter #(not (bit-test n (+ c0 %)))
                    (range)))]
    (+ n
       (bit-shift-left 1 c0)
       (bit-shift-left 1 (dec c1))
       -1)))

(defn get-prev-arith [n]
  {:pre [(pos? n)]}
  (let [c1 (first
            (filter #(not (bit-test n %))
                    (range)))
        c0 (first
            (filter #(bit-test n (+ c1 %))
                    (range)))]
    (- n
       (bit-shift-left 1 c1)
       (bit-shift-left 1 (dec c0))
       -1)))
