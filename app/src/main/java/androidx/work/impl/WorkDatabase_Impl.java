package androidx.work.impl;

import defpackage.b43;
import defpackage.ba0;
import defpackage.e32;
import defpackage.f32;
import defpackage.f43;
import defpackage.hk2;
import defpackage.ik2;
import defpackage.j43;
import defpackage.k43;
import defpackage.km2;
import defpackage.ol2;
import defpackage.p33;
import defpackage.pc0;
import defpackage.pl2;
import defpackage.q33;
import defpackage.qc0;
import defpackage.qw1;
import defpackage.r90;
import defpackage.rw1;
import defpackage.s33;
import defpackage.t33;
import defpackage.t52;
import defpackage.v52;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {
    private volatile b43 q;
    private volatile pc0 r;
    private volatile j43 s;
    private volatile ol2 t;
    private volatile p33 u;
    private volatile s33 v;
    private volatile qw1 w;

    @Override // androidx.work.impl.WorkDatabase
    public pc0 F() {
        pc0 pc0Var;
        if (this.r != null) {
            return this.r;
        }
        synchronized (this) {
            try {
                if (this.r == null) {
                    this.r = new qc0(this);
                }
                pc0Var = this.r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return pc0Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public qw1 G() {
        qw1 qw1Var;
        if (this.w != null) {
            return this.w;
        }
        synchronized (this) {
            try {
                if (this.w == null) {
                    this.w = new rw1(this);
                }
                qw1Var = this.w;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qw1Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public ol2 H() {
        ol2 ol2Var;
        if (this.t != null) {
            return this.t;
        }
        synchronized (this) {
            try {
                if (this.t == null) {
                    this.t = new pl2(this);
                }
                ol2Var = this.t;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ol2Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public p33 I() {
        p33 p33Var;
        if (this.u != null) {
            return this.u;
        }
        synchronized (this) {
            try {
                if (this.u == null) {
                    this.u = new q33(this);
                }
                p33Var = this.u;
            } catch (Throwable th) {
                throw th;
            }
        }
        return p33Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public s33 J() {
        s33 s33Var;
        if (this.v != null) {
            return this.v;
        }
        synchronized (this) {
            try {
                if (this.v == null) {
                    this.v = new t33(this);
                }
                s33Var = this.v;
            } catch (Throwable th) {
                throw th;
            }
        }
        return s33Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public b43 K() {
        b43 b43Var;
        if (this.q != null) {
            return this.q;
        }
        synchronized (this) {
            try {
                if (this.q == null) {
                    this.q = new f43(this);
                }
                b43Var = this.q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return b43Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public j43 L() {
        j43 j43Var;
        if (this.s != null) {
            return this.s;
        }
        synchronized (this) {
            try {
                if (this.s == null) {
                    this.s = new k43(this);
                }
                j43Var = this.s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j43Var;
    }

    @Override // defpackage.t52
    protected androidx.room.d g() {
        return new androidx.room.d(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // defpackage.t52
    protected ik2 h(ba0 ba0Var) {
        return ba0Var.c.a(ik2.b.a(ba0Var.a).d(ba0Var.b).c(new v52(ba0Var, new a(23), "86254750241babac4b8d52996a675549", "1cbd3130fa23b59692c061c594c16cc0")).b());
    }

    @Override // defpackage.t52
    public List j(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b());
        arrayList.add(new c());
        arrayList.add(new d());
        arrayList.add(new e());
        arrayList.add(new f());
        arrayList.add(new g());
        arrayList.add(new h());
        arrayList.add(new i());
        return arrayList;
    }

    @Override // defpackage.t52
    public Set p() {
        return new HashSet();
    }

    @Override // defpackage.t52
    protected Map q() {
        HashMap hashMap = new HashMap();
        hashMap.put(b43.class, f43.I());
        hashMap.put(pc0.class, qc0.e());
        hashMap.put(j43.class, k43.d());
        hashMap.put(ol2.class, pl2.h());
        hashMap.put(p33.class, q33.c());
        hashMap.put(s33.class, t33.c());
        hashMap.put(qw1.class, rw1.c());
        hashMap.put(e32.class, f32.a());
        return hashMap;
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends v52.b {
        a(int i) {
            super(i);
        }

        @Override // v52.b
        public void a(hk2 hk2Var) {
            hk2Var.o("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            hk2Var.o("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
            hk2Var.o("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
            hk2Var.o("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `trace_tag` TEXT, `required_network_type` INTEGER NOT NULL, `required_network_request` BLOB NOT NULL DEFAULT x'', `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
            hk2Var.o("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
            hk2Var.o("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
            hk2Var.o("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            hk2Var.o("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
            hk2Var.o("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            hk2Var.o("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            hk2Var.o("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
            hk2Var.o("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            hk2Var.o("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            hk2Var.o("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            hk2Var.o("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')");
        }

        @Override // v52.b
        public void b(hk2 hk2Var) {
            hk2Var.o("DROP TABLE IF EXISTS `Dependency`");
            hk2Var.o("DROP TABLE IF EXISTS `WorkSpec`");
            hk2Var.o("DROP TABLE IF EXISTS `WorkTag`");
            hk2Var.o("DROP TABLE IF EXISTS `SystemIdInfo`");
            hk2Var.o("DROP TABLE IF EXISTS `WorkName`");
            hk2Var.o("DROP TABLE IF EXISTS `WorkProgress`");
            hk2Var.o("DROP TABLE IF EXISTS `Preference`");
            List list = ((t52) WorkDatabase_Impl.this).h;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((t52.b) it.next()).b(hk2Var);
                }
            }
        }

        @Override // v52.b
        public void c(hk2 hk2Var) {
            List list = ((t52) WorkDatabase_Impl.this).h;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((t52.b) it.next()).a(hk2Var);
                }
            }
        }

        @Override // v52.b
        public void d(hk2 hk2Var) {
            ((t52) WorkDatabase_Impl.this).a = hk2Var;
            hk2Var.o("PRAGMA foreign_keys = ON");
            WorkDatabase_Impl.this.w(hk2Var);
            List list = ((t52) WorkDatabase_Impl.this).h;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((t52.b) it.next()).c(hk2Var);
                }
            }
        }

        @Override // v52.b
        public void f(hk2 hk2Var) {
            r90.a(hk2Var);
        }

        @Override // v52.b
        public v52.c g(hk2 hk2Var) {
            HashMap hashMap = new HashMap(2);
            hashMap.put("work_spec_id", new km2.a("work_spec_id", "TEXT", true, 1, null, 1));
            hashMap.put("prerequisite_id", new km2.a("prerequisite_id", "TEXT", true, 2, null, 1));
            HashSet hashSet = new HashSet(2);
            hashSet.add(new km2.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            hashSet.add(new km2.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new km2.e("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            hashSet2.add(new km2.e("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id"), Arrays.asList("ASC")));
            km2 km2Var = new km2("Dependency", hashMap, hashSet, hashSet2);
            km2 a = km2.a(hk2Var, "Dependency");
            if (!km2Var.equals(a)) {
                return new v52.c(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + km2Var + "\n Found:\n" + a);
            }
            HashMap hashMap2 = new HashMap(32);
            hashMap2.put("id", new km2.a("id", "TEXT", true, 1, null, 1));
            hashMap2.put("state", new km2.a("state", "INTEGER", true, 0, null, 1));
            hashMap2.put("worker_class_name", new km2.a("worker_class_name", "TEXT", true, 0, null, 1));
            hashMap2.put("input_merger_class_name", new km2.a("input_merger_class_name", "TEXT", true, 0, null, 1));
            hashMap2.put("input", new km2.a("input", "BLOB", true, 0, null, 1));
            hashMap2.put("output", new km2.a("output", "BLOB", true, 0, null, 1));
            hashMap2.put("initial_delay", new km2.a("initial_delay", "INTEGER", true, 0, null, 1));
            hashMap2.put("interval_duration", new km2.a("interval_duration", "INTEGER", true, 0, null, 1));
            hashMap2.put("flex_duration", new km2.a("flex_duration", "INTEGER", true, 0, null, 1));
            hashMap2.put("run_attempt_count", new km2.a("run_attempt_count", "INTEGER", true, 0, null, 1));
            hashMap2.put("backoff_policy", new km2.a("backoff_policy", "INTEGER", true, 0, null, 1));
            hashMap2.put("backoff_delay_duration", new km2.a("backoff_delay_duration", "INTEGER", true, 0, null, 1));
            hashMap2.put("last_enqueue_time", new km2.a("last_enqueue_time", "INTEGER", true, 0, "-1", 1));
            hashMap2.put("minimum_retention_duration", new km2.a("minimum_retention_duration", "INTEGER", true, 0, null, 1));
            hashMap2.put("schedule_requested_at", new km2.a("schedule_requested_at", "INTEGER", true, 0, null, 1));
            hashMap2.put("run_in_foreground", new km2.a("run_in_foreground", "INTEGER", true, 0, null, 1));
            hashMap2.put("out_of_quota_policy", new km2.a("out_of_quota_policy", "INTEGER", true, 0, null, 1));
            hashMap2.put("period_count", new km2.a("period_count", "INTEGER", true, 0, "0", 1));
            hashMap2.put("generation", new km2.a("generation", "INTEGER", true, 0, "0", 1));
            hashMap2.put("next_schedule_time_override", new km2.a("next_schedule_time_override", "INTEGER", true, 0, "9223372036854775807", 1));
            hashMap2.put("next_schedule_time_override_generation", new km2.a("next_schedule_time_override_generation", "INTEGER", true, 0, "0", 1));
            hashMap2.put("stop_reason", new km2.a("stop_reason", "INTEGER", true, 0, "-256", 1));
            hashMap2.put("trace_tag", new km2.a("trace_tag", "TEXT", false, 0, null, 1));
            hashMap2.put("required_network_type", new km2.a("required_network_type", "INTEGER", true, 0, null, 1));
            hashMap2.put("required_network_request", new km2.a("required_network_request", "BLOB", true, 0, "x''", 1));
            hashMap2.put("requires_charging", new km2.a("requires_charging", "INTEGER", true, 0, null, 1));
            hashMap2.put("requires_device_idle", new km2.a("requires_device_idle", "INTEGER", true, 0, null, 1));
            hashMap2.put("requires_battery_not_low", new km2.a("requires_battery_not_low", "INTEGER", true, 0, null, 1));
            hashMap2.put("requires_storage_not_low", new km2.a("requires_storage_not_low", "INTEGER", true, 0, null, 1));
            hashMap2.put("trigger_content_update_delay", new km2.a("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
            hashMap2.put("trigger_max_content_delay", new km2.a("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
            hashMap2.put("content_uri_triggers", new km2.a("content_uri_triggers", "BLOB", true, 0, null, 1));
            HashSet hashSet3 = new HashSet(0);
            HashSet hashSet4 = new HashSet(2);
            hashSet4.add(new km2.e("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at"), Arrays.asList("ASC")));
            hashSet4.add(new km2.e("index_WorkSpec_last_enqueue_time", false, Arrays.asList("last_enqueue_time"), Arrays.asList("ASC")));
            km2 km2Var2 = new km2("WorkSpec", hashMap2, hashSet3, hashSet4);
            km2 a2 = km2.a(hk2Var, "WorkSpec");
            if (!km2Var2.equals(a2)) {
                return new v52.c(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + km2Var2 + "\n Found:\n" + a2);
            }
            HashMap hashMap3 = new HashMap(2);
            hashMap3.put("tag", new km2.a("tag", "TEXT", true, 1, null, 1));
            hashMap3.put("work_spec_id", new km2.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet5 = new HashSet(1);
            hashSet5.add(new km2.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet6 = new HashSet(1);
            hashSet6.add(new km2.e("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            km2 km2Var3 = new km2("WorkTag", hashMap3, hashSet5, hashSet6);
            km2 a3 = km2.a(hk2Var, "WorkTag");
            if (!km2Var3.equals(a3)) {
                return new v52.c(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + km2Var3 + "\n Found:\n" + a3);
            }
            HashMap hashMap4 = new HashMap(3);
            hashMap4.put("work_spec_id", new km2.a("work_spec_id", "TEXT", true, 1, null, 1));
            hashMap4.put("generation", new km2.a("generation", "INTEGER", true, 2, "0", 1));
            hashMap4.put("system_id", new km2.a("system_id", "INTEGER", true, 0, null, 1));
            HashSet hashSet7 = new HashSet(1);
            hashSet7.add(new km2.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            km2 km2Var4 = new km2("SystemIdInfo", hashMap4, hashSet7, new HashSet(0));
            km2 a4 = km2.a(hk2Var, "SystemIdInfo");
            if (!km2Var4.equals(a4)) {
                return new v52.c(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + km2Var4 + "\n Found:\n" + a4);
            }
            HashMap hashMap5 = new HashMap(2);
            hashMap5.put("name", new km2.a("name", "TEXT", true, 1, null, 1));
            hashMap5.put("work_spec_id", new km2.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet8 = new HashSet(1);
            hashSet8.add(new km2.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet9 = new HashSet(1);
            hashSet9.add(new km2.e("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            km2 km2Var5 = new km2("WorkName", hashMap5, hashSet8, hashSet9);
            km2 a5 = km2.a(hk2Var, "WorkName");
            if (!km2Var5.equals(a5)) {
                return new v52.c(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + km2Var5 + "\n Found:\n" + a5);
            }
            HashMap hashMap6 = new HashMap(2);
            hashMap6.put("work_spec_id", new km2.a("work_spec_id", "TEXT", true, 1, null, 1));
            hashMap6.put("progress", new km2.a("progress", "BLOB", true, 0, null, 1));
            HashSet hashSet10 = new HashSet(1);
            hashSet10.add(new km2.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            km2 km2Var6 = new km2("WorkProgress", hashMap6, hashSet10, new HashSet(0));
            km2 a6 = km2.a(hk2Var, "WorkProgress");
            if (!km2Var6.equals(a6)) {
                return new v52.c(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + km2Var6 + "\n Found:\n" + a6);
            }
            HashMap hashMap7 = new HashMap(2);
            hashMap7.put("key", new km2.a("key", "TEXT", true, 1, null, 1));
            hashMap7.put("long_value", new km2.a("long_value", "INTEGER", false, 0, null, 1));
            km2 km2Var7 = new km2("Preference", hashMap7, new HashSet(0), new HashSet(0));
            km2 a7 = km2.a(hk2Var, "Preference");
            if (km2Var7.equals(a7)) {
                return new v52.c(true, null);
            }
            return new v52.c(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + km2Var7 + "\n Found:\n" + a7);
        }

        @Override // v52.b
        public void e(hk2 hk2Var) {
        }
    }
}
