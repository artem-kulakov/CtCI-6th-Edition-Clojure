(ns chapter-5.chapter-5-q7-test
  (:require [clojure.test :refer [deftest is]]
            [chapter-5.chapter-5-q7 :refer [swap-odd-even-bits]]))

(deftest swap-odd-even-bits-test
  (is (= 183 (swap-odd-even-bits 123)))
  (is (= 980 (swap-odd-even-bits 1000)))
  (is (= 59442 (swap-odd-even-bits 54321))))
