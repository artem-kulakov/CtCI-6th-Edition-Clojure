(ns chapter-4.chapter-4-q9-test
  (:require [clojure.test :refer [deftest is]]
            [chapter-4.chapter-4-q9 :refer [all-sequences]]
            [clojure.zip :as zip]))

(defn- tree [btree]
  (zip/zipper vector? rest
              (fn [[x _ _] children]
                (vec (cons x children)))
              btree))

(def tree-arrays
  ['(4 2 1 3 6 5 7 8)
   '(4 2 1 6 3 5 7 8)
   '(4 2 1 6 5 3 7 8)
   '(4 2 1 6 5 7 3 8)
   '(4 2 1 6 5 7 8 3)
   '(4 2 6 1 3 5 7 8)
   '(4 2 6 1 5 3 7 8)
   '(4 2 6 1 5 7 3 8)
   '(4 2 6 1 5 7 8 3)
   '(4 2 6 5 1 3 7 8)
   '(4 2 6 5 1 7 3 8)
   '(4 2 6 5 1 7 8 3)
   '(4 2 6 5 7 1 3 8)
   '(4 2 6 5 7 1 8 3)
   '(4 2 6 5 7 8 1 3)
   '(4 6 2 1 3 5 7 8)
   '(4 6 2 1 5 3 7 8)
   '(4 6 2 1 5 7 3 8)
   '(4 6 2 1 5 7 8 3)
   '(4 6 2 5 1 3 7 8)
   '(4 6 2 5 1 7 3 8)
   '(4 6 2 5 1 7 8 3)
   '(4 6 2 5 7 1 3 8)
   '(4 6 2 5 7 1 8 3)
   '(4 6 2 5 7 8 1 3)
   '(4 6 5 2 1 3 7 8)
   '(4 6 5 2 1 7 3 8)
   '(4 6 5 2 1 7 8 3)
   '(4 6 5 2 7 1 3 8)
   '(4 6 5 2 7 1 8 3)
   '(4 6 5 2 7 8 1 3)
   '(4 6 5 7 2 1 3 8)
   '(4 6 5 7 2 1 8 3)
   '(4 6 5 7 2 8 1 3)
   '(4 6 5 7 8 2 1 3)])

(deftest all-sequences-test
  (is (= tree-arrays (all-sequences (tree [4 [2 [1] [3]] [6 [5] [7 nil [8]]]]))))
  (is (= ['(2 1 3) '(2 3 1)] (all-sequences (tree [2 [1] [3]])))))
