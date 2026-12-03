from collections import Counter
import re

text = input("Enter a sentence: ").lower()
words = re.findall(r"\b\w+\b", text)
print(Counter(words))
