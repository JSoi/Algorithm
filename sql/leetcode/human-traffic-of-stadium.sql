WITH S1(ID, VISIT_DATE) AS (SELECT ID, VISIT_DATE
                            FROM STADIUM
                            WHERE PEOPLE >= 100)
SELECT *
FROM STADIUM S
WHERE EXISTS (SELECT D1.ID AS ID
              FROM S1 AS D1
                       JOIN (SELECT D2.ID         AS D2_ID,
                                    D3.ID         AS D3_ID,
                                    D2.VISIT_DATE AS D2_VISIT_DATE,
                                    D3.VISIT_DATE AS D3_VISIT_DATE
                             FROM S1 AS D2
                                      JOIN S1 AS D3
                             WHERE D2.ID + 1 = D3.ID) AS D1D2
                            ON D1.ID + 1 = D1D2.D2_ID
              WHERE S.ID BETWEEN D1.ID AND D1.ID + 2)