create table if not exists cowork_parallel_session_hanlder(
parallel_session_id bigint not null,
user_id bigint null,
primary_session_id bigint null,
secondary_session_id bigint null,
session_start_time varchar(255) null,
last_activity_time varchar(255) null,
ip_address varchar(255) null,
device_fingerprint varchar(255) null,
allowed_parallel_sessions bigint null,
current_parallel_sessions bigint null,
policy_violation_flag varchar(255) null,
constraint cowork_parallel_session_hanlder_pk primary key(parallel_session_id));