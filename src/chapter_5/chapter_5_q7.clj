(ns chapter-5.chapter-5-q7)

(defn swap-odd-even-bits [x]
  (bit-or
   (unsigned-bit-shift-right (bit-and x 0xaaaaaaaa) 1)
   (bit-shift-left (bit-and x 0x55555555) 1)))
