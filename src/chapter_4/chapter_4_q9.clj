(ns chapter-4.chapter-4-q9
  (:require [clojure.zip :as zip]))

(defn- weave-lists
  [firstt secondd results prefix]
  (if (or (empty? firstt) (empty? secondd))
    (conj results (concat prefix firstt secondd))
    (as-> results result
      (weave-lists (rest firstt)
                   secondd
                   result
                   (conj prefix (first firstt)))
      (weave-lists firstt
                   (rest secondd)
                   result
                   (conj prefix (first secondd))))))

(defn all-sequences [node]
  (if (-> node first nil?)
    [[]]
    (let [prefix [(-> node zip/node first)]
          left-seq (all-sequences (zip/down node))
          right-seq (all-sequences (-> node zip/down zip/right))]
      (first (for [left left-seq
                   right right-seq]
               (weave-lists left right [] prefix))))))
