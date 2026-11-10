INSERT INTO users VALUES ('U001', 'clerk1',  'clerk123', 'CLERK',      NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO users VALUES ('U002', 'kabo',    'kabo123',  'INDIVIDUAL', 'Plot 1234, Block 6, Gaborone', 'Kabo',   'Molefe', '123456789', TRUE,  NULL, NULL);
INSERT INTO users VALUES ('U003', 'neo',     'neo123',   'INDIVIDUAL', 'Plot 55, Tlokweng',            'Neo',    'Dube',   '234567891', FALSE, NULL, NULL);
INSERT INTO users VALUES ('U004', 'thato',   'thato123', 'INDIVIDUAL', 'Plot 908, Mogoditshane',       'Thato',  'Kgosi',  '345678912', TRUE,  NULL, NULL);
INSERT INTO users VALUES ('U005', 'lesego',  'lesego123','INDIVIDUAL', 'Plot 77, Phakalane',           'Lesego', 'Tau',    'EN1234567', TRUE,  NULL, NULL);
INSERT INTO users VALUES ('U006', 'kalahari','kal123',   'COMPANY',    'Plot 50369, Fairgrounds, Gaborone', NULL, NULL, NULL, NULL, 'Kalahari Tech (Pty) Ltd', 'BW00001234567');
INSERT INTO users VALUES ('U007', 'tswelelo','tsw123',   'COMPANY',    'Plot 12, Main Mall, Gaborone', NULL, NULL, NULL, NULL, 'Tswelelo Bakery (Pty) Ltd', 'BW00007654321');
INSERT INTO users VALUES ('U008', 'clerk2',  'clerk456', 'CLERK',      NULL, NULL, NULL, NULL, NULL, NULL, NULL);

INSERT INTO accounts VALUES ('ACC1001', 'U002', 'Savings',    1000.00, 'Main Branch', 'FUNDED', NULL, NULL);
INSERT INTO accounts VALUES ('ACC1002', 'U002', 'Cheque',     7500.00, 'Main Branch', 'FUNDED', 'Kgalagadi Mining Ltd', 'Plot 100, Jwaneng');
INSERT INTO accounts VALUES ('ACC1003', 'U003', 'Investment',  500.00, 'Main Branch', 'FUNDED', NULL, NULL);
INSERT INTO accounts VALUES ('ACC1004', 'U004', 'Savings',       0.00, 'Main Branch', 'EMPTY',  NULL, NULL);
INSERT INTO accounts VALUES ('ACC1005', 'U006', 'Investment', 20000.00,'Main Branch', 'FUNDED', NULL, NULL);
INSERT INTO accounts VALUES ('ACC1006', 'U007', 'Savings',    3500.00, 'Main Branch', 'FUNDED', NULL, NULL);
INSERT INTO accounts VALUES ('ACC1007', 'U005', 'Cheque',     6000.00, 'Main Branch', 'FUNDED', 'Gaborone Water Works', 'Plot 3, Broadhurst');

INSERT INTO transactions VALUES ('ACC1001-1', 'ACC1001', 'DEPOSIT',    1000.00, '2026-11-01', 1000.00, 'Deposit');
INSERT INTO transactions VALUES ('ACC1002-1', 'ACC1002', 'DEPOSIT',    8000.00, '2026-11-01', 8000.00, 'Salary');
INSERT INTO transactions VALUES ('ACC1002-2', 'ACC1002', 'WITHDRAWAL',  500.00, '2026-11-03', 7500.00, 'Withdrawal');
INSERT INTO transactions VALUES ('ACC1003-1', 'ACC1003', 'DEPOSIT',     500.00, '2026-11-02',  500.00, 'Opening deposit');
INSERT INTO transactions VALUES ('ACC1005-1', 'ACC1005', 'DEPOSIT',   20000.00, '2026-11-02', 20000.00,'Opening deposit');
INSERT INTO transactions VALUES ('ACC1006-1', 'ACC1006', 'DEPOSIT',    3500.00, '2026-11-04', 3500.00, 'Deposit');
INSERT INTO transactions VALUES ('ACC1007-1', 'ACC1007', 'DEPOSIT',    6000.00, '2026-11-05', 6000.00, 'Salary');