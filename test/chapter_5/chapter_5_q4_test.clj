(ns chapter-5.chapter-5-q4-test
  (:require [clojure.test :refer [deftest is]]
            [chapter-5.chapter-5-q4 :refer [get-next get-prev get-next-arith get-prev-arith]]))

(deftest get-next-test
  (is (= 125 (get-next 123)))
  (is (= 13967 (get-next 13948)))
  (is (= 1000064 (get-next 1000000))))

(deftest get-prev-test
  (is (= 119 (get-prev 123)))
  (is (= 13946 (get-prev 13948)))
  (is (= 999968 (get-prev 1000000))))

(deftest get-next-arith-test
  (is (= 125 (get-next-arith 123)))
  (is (= 13967 (get-next-arith 13948)))
  (is (= 1000064 (get-next-arith 1000000))))

(deftest get-prev-arith-test
  (is (= 119 (get-prev-arith 123)))
  (is (= 13946 (get-prev-arith 13948)))
  (is (= 999968 (get-prev-arith 1000000))))
