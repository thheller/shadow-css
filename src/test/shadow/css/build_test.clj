(ns shadow.css.build-test
  (:require
    [clojure.string :as str]
    [clojure.test :as ct :refer (deftest is)]
    [shadow.css.build :as build]))

(deftest space-aliases-use-margin
  (let [aliases (:aliases (build/start))]
    ;; like tailwind, the space between children is added via margin on all but the first child.
    ;; padding, or setting both sides, would override py-*/px-* on the child itself.
    (is (= [["& > * + *" {:margin-top "0.25rem"}]] (:space-y-1 aliases)))
    (is (= [["& > * + *" {:margin-left "2rem"}]] (:space-x-8 aliases)))))

(deftest space-aliases-only-set-margin
  (let [aliases (:aliases (build/start))
        space-aliases (filter (fn [[k _]] (str/starts-with? (name k) "space-")) aliases)
        props (set (for [[_ rules] space-aliases
                         [_ props] rules
                         prop (keys props)]
                     prop))]
    (is (seq space-aliases))
    (is (= #{:margin-top :margin-left} props))))
