--
-- Created by IntelliJ IDEA.
-- User: amy
-- Date: 2026-06-08
-- Time: 20:58:12
-- To change this template use File | Settings | File Templates.
--

-- 比较线程标示与锁中的标示是否一致
if(redis.call('get', KEYS[1]) == ARGV[1]) then
    -- 释放锁 del key
    return redis.call('del', KEYS[1])
end
return 0