(ns chapter-5.chapter-5-q2-test
  (:require [clojure.test :refer [deftest is]]
            [chapter-5.chapter-5-q2 :refer [print-binary print-binary-2]]))

(deftest print-binary-test
  (is (= ".11" (print-binary 0.75)))
  (is (= ".101" (print-binary 0.625)))
  (is (= ".1" (print-binary 0.5)))
  (is (= ".01" (print-binary 0.25)))
  (is (= ".001" (print-binary 0.125))))

(deftest print-binary-2-test
  (is (= ".11" (print-binary-2 0.75)))
  (is (= ".101" (print-binary-2 0.625)))
  (is (= ".1" (print-binary-2 0.5)))
  (is (= ".01" (print-binary-2 0.25)))
  (is (= ".001" (print-binary-2 0.125))))
