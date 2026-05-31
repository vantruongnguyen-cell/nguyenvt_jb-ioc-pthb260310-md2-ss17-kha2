CREATE TABLE tasks (
    id SERIAL PRIMARY KEY,
    task_name VARCHAR(255) NOT NULL,
    status VARCHAR(50) DEFAULT 'chưa hoàn thành'
);

-- 1. Thêm công việc
CREATE OR REPLACE PROCEDURE add_task(p_name TEXT, p_status TEXT)
LANGUAGE plpgsql AS $$
BEGIN
    INSERT INTO tasks (task_name, status) VALUES (p_name, p_status);
END; $$;

-- 2. Cập nhật trạng thái
CREATE OR REPLACE PROCEDURE update_task_status(p_id INT, p_status TEXT)
LANGUAGE plpgsql AS $$
BEGIN
    UPDATE tasks SET status = p_status WHERE id = p_id;
END; $$;

-- 3. Xóa công việc
CREATE OR REPLACE PROCEDURE delete_task(p_id INT)
LANGUAGE plpgsql AS $$
BEGIN
    DELETE FROM tasks WHERE id = p_id;
END; $$;

-- 4. Liệt kê công việc (Function)
CREATE OR REPLACE FUNCTION list_tasks() 
RETURNS TABLE(id INT, task_name VARCHAR, status VARCHAR) LANGUAGE plpgsql AS $$
BEGIN
    RETURN QUERY SELECT t.id, t.task_name, t.status FROM tasks t ORDER BY t.id;
END; $$;

-- 5. Tìm kiếm (Function)
CREATE OR REPLACE FUNCTION search_task_by_name(p_search TEXT) 
RETURNS TABLE(id INT, task_name VARCHAR, status VARCHAR) LANGUAGE plpgsql AS $$
BEGIN
    RETURN QUERY SELECT t.id, t.task_name, t.status FROM tasks t 
                 WHERE t.task_name ILIKE '%' || p_search || '%';
END; $$;

-- 6. Thống kê (Function trả về bảng 2 cột)
CREATE OR REPLACE FUNCTION task_statistics() 
RETURNS TABLE(stat_status VARCHAR, total BIGINT) LANGUAGE plpgsql AS $$
BEGIN
    RETURN QUERY SELECT t.status, COUNT(*) FROM tasks t GROUP BY t.status;
END; $$;
