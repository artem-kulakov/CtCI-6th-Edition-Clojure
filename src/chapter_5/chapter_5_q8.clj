(ns chapter-5.chapter-5-q8)

(defn draw-line [screen width x1 x2 y]
  (let [start-offset (rem x1 8)
        first-full-byte (cond-> (quot x1 8)
                          (not= start-offset 0) inc)
        end-offset (rem x2 8)
        last-full-byte (cond-> (quot x2 8)
                         (not= end-offset 7) dec)
        screen (reduce
                (fn [screen b] (assoc screen (+ (* width 1/8 y) b) 0xFF))
                screen
                (range first-full-byte (inc last-full-byte)))
        start-mask (bit-shift-right 0xFF start-offset)
        end-mask (bit-and 0xFF (bit-not (bit-shift-right 0xFF (inc end-offset))))]
    (if (= (quot x1 8) (quot x2 8))
      (update screen (+ (* width 1/8 y) (quot x1 8)) #(bit-or % (bit-and start-mask end-mask)))
      (cond-> screen
        (not= start-offset 0) (update (+ (* width 1/8 y) first-full-byte -1) #(bit-or % start-mask))
        (not= end-offset 7) (update (+ (* width 1/8 y) last-full-byte 1) #(bit-or % end-mask))))))
