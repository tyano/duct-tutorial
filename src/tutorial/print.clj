(ns tutorial.print
  (:require [integrant.core :as ig]))

(defn hello [_options]
  (println "Hello World"))

(defmethod ig/init-key ::name-giver
  [_ {:keys [name]}]
  name)