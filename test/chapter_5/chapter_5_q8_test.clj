(ns chapter-5.chapter-5-q8-test
  (:require [clojure.test :refer [deftest is]]
            [chapter-5.chapter-5-q8 :refer [draw-line]]))

(defn map-to-binary [integers]
  (map #(Integer/toBinaryString %) integers))

(deftest draw-line-test
  (is (= '("1111" "11110000" "0" "0" "0" "0")
         (map-to-binary (draw-line [0 0 0 0 0 0] 24 4 11 0))))
  (is (= '("0" "0" "0" "1110")
         (map-to-binary (draw-line [0 0 0 0] 16 12 14 1))))
  (is (= '("0" "0" "0" "0" "0" "11111111")
         (map-to-binary (draw-line [0 0 0 0 0 0] 16 8 15 2)))))
