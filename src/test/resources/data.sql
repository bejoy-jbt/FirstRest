INSERT INTO studentdetails (studentid, firstname, lastname, studentdob)
VALUES (101, 'Bejoy', 'BJT', '2000-01-15');

INSERT INTO studentdetails (studentid, firstname, lastname, studentdob)
VALUES (102, 'Sudharsan', 'B', '1999-05-10');

INSERT INTO studentdetails (studentid, firstname, lastname, studentdob)
VALUES (103, 'Pugalvanan', 'K', '2001-03-20');

INSERT INTO studentmarks (markid, testno, submark1, submark2, submark3, studentid) VALUES ('M101', 1, '85', '90', '88', 101); 
INSERT INTO studentmarks (markid, testno, submark1, submark2, submark3, studentid) VALUES ('M102', 2, '78', '82', '80', 101); 

INSERT INTO studentmarks (markid, testno, submark1, submark2, submark3, studentid) VALUES ('M201', 1, '92', '95', '89', 102); 

INSERT INTO studentmarks (markid, testno, submark1, submark2, submark3, studentid) VALUES ('M301', 1, '70', '75', '72', 103);