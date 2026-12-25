DROP TABLE IF EXISTS "user";

CREATE TABLE "user"
(
    id   BIGINT      NOT NULL,
    name VARCHAR(30) DEFAULT NULL,
    age  INT         DEFAULT NULL,
    email VARCHAR(50) DEFAULT NULL,
    CONSTRAINT pk_user PRIMARY KEY (id)
);

COMMENT ON TABLE "user" IS '用户表';
COMMENT ON COLUMN "user".id IS '主键ID';
COMMENT ON COLUMN "user".name IS '姓名';
COMMENT ON COLUMN "user".age IS '年龄';
COMMENT ON COLUMN "user".email IS '邮箱';
