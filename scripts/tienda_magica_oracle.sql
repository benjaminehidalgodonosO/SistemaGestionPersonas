DROP TABLE POCION CASCADE CONSTRAINTS;
DROP TABLE ESPADA CASCADE CONSTRAINTS;
DROP TABLE ARMADURA CASCADE CONSTRAINTS;
DROP TABLE ITEM_MAGICO CASCADE CONSTRAINTS;

CREATE TABLE ITEM_MAGICO (
                             CODIGO     VARCHAR2(25) PRIMARY KEY,
                             NOMBRE     VARCHAR2(80) NOT NULL,
                             RAREZA     VARCHAR2(20) NOT NULL,
                             STOCK      NUMBER(6) NOT NULL,
                             ESTADO     VARCHAR2(20) DEFAULT 'DISPONIBLE' NOT NULL,
                             TIPO_ITEM  VARCHAR2(20) NOT NULL,
                             COSTO_ITEM NUMBER(10, 2) NOT NULL
);

CREATE TABLE ESPADA (
                        CODIGO          VARCHAR2(25) PRIMARY KEY,
                        DANO_FISICO     NUMBER(6) NOT NULL,
                        ELEMENTO_MAGICO VARCHAR2(30) NOT NULL,
                        ES_DOS_MANOS    NUMBER(1) NOT NULL,
                        CONSTRAINT FK_ESPADA_ITEM FOREIGN KEY (CODIGO)
                            REFERENCES ITEM_MAGICO (CODIGO) ON DELETE CASCADE
);

CREATE TABLE ARMADURA (
                          CODIGO         VARCHAR2(25) PRIMARY KEY,
                          DEF_FISICA     NUMBER(6) NOT NULL,
                          DEF_MAGICA     NUMBER(6) NOT NULL,
                          MATERIAL       VARCHAR2(40) NOT NULL,
                          PESO_KG        NUMBER(6, 2) NOT NULL,
                          ENCANTABLE     NUMBER(1) NOT NULL,
                          CONSTRAINT FK_ARMADURA_ITEM FOREIGN KEY (CODIGO)
                              REFERENCES ITEM_MAGICO (CODIGO) ON DELETE CASCADE
);

CREATE TABLE POCION (
                        CODIGO             VARCHAR2(25) PRIMARY KEY,
                        TIPO_POCION        VARCHAR2(20) NOT NULL,
                        PUNTOS_RESTAURADOS NUMBER(6) NOT NULL,
                        DOSIS_ML           NUMBER(6) NOT NULL,
                        CONSTRAINT FK_POCION_ITEM FOREIGN KEY (CODIGO)
                            REFERENCES ITEM_MAGICO (CODIGO) ON DELETE CASCADE
);

INSERT INTO ITEM_MAGICO VALUES ('ESP-FUE-01', 'Hoja Solar de Ashborne', 'LEGENDARIO', 2, 'DISPONIBLE', 'ESPADA', 1850.00);
INSERT INTO ESPADA VALUES ('ESP-FUE-01', 85, 'FUEGO', 0);

INSERT INTO ITEM_MAGICO VALUES ('ARM-MIT-01', 'Cota de Mithril del Alba', 'EPICO', 4, 'DISPONIBLE', 'ARMADURA', 1300.00);
INSERT INTO ARMADURA VALUES ('ARM-MIT-01', 55, 65, 'Mithril', 7.50, 1);

INSERT INTO ITEM_MAGICO VALUES ('POC-CUR-01', 'Poción de Vitalidad Mayor', 'RARO', 12, 'DISPONIBLE', 'POCION', 150.00);
INSERT INTO POCION VALUES ('POC-CUR-01', 'CURACION', 120, 250);

COMMIT;