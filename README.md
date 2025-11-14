Design and Analysis of Algorithms

Additional assignment: Knuth–Morris–Pratt algorithm

Student name: Adilet Kabiyev

Student group: SE-2433


Knuth-Morris-Pratt (KMP) algorithm is an efficient string searching algorithm used to find pattern string within a text string. It achieves almost linear time complexity.


Algorithm consists of two parts: LPS construction and searching for pattern.


LPS – longest prefix suffix, stores length of the longest proper prefix. Its better than Naive approach, because LPS will skip unneeded comparison if it finds mismatch.

Searching – compares letters in pattern with text. Searching will continue even if mismatch was found, which means the searching will not go from the beginning but rather continue on. If pattern was found, it will mark starting position/index of the pattern in the text.



KMP algorithm time complexity

O(n) for searching. n = length of text

O(m) for LPS. m = length of pattern

Overall O(n+m), which almost achieves linear time complexity

 
 

 
<img width="974" height="267" alt="image" src="https://github.com/user-attachments/assets/eebd24db-b76f-4a11-845e-0c12d4b55260" />

<img width="760" height="317" alt="image" src="https://github.com/user-attachments/assets/630f2317-ff06-4750-b69c-d8828a1f4e74" />

<img width="974" height="264" alt="image" src="https://github.com/user-attachments/assets/04d9b39b-2c17-4be5-81a8-667ec4f5c13f" />

<img width="974" height="243" alt="image" src="https://github.com/user-attachments/assets/52e58ba9-688a-48b4-a5e6-c99eb16d4eed" />

Implementing the quicksort algorithm efficiently requires careful handling of pivot selection, recursive calls, and partitioning, while the time complexity remains O(n log n) on average and the space complexity depends on the depth of recursion. – full text





Collected metrics:

Time in nanoseconds

Comparison – number of comparisons of characters in text with pattern

Space used = approximate about of space memory used by LPS. Approximate as transforming the pattern word into bytes, word*4. That’s why word ‘test’ has space memory of 16, word ‘complexity’ – 40.




Testing with JUnit

Testing was done to check for algorithms core correctness, finding pattern if there is no pattern in text, multiple matches found in text, empty text, single character pattern, and LPS proper computation.

Conclusion

The Knuth-Morris-Pratt algorithm is an efficient string searching method that avoids unneeded comparisons by using the LPS. This allows KMP to achieve almost linear time complexity O(n+m), making it much faster than the Naive approach O(n*m). For conclusion, KMP algorithm is fast and efficient, showing great performance regardless of the input text or pattern.

