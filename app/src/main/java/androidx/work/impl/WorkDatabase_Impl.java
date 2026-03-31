package androidx.work.impl;

import androidx.room.c;
import androidx.work.impl.WorkDatabase_Impl;
import defpackage.ah3;
import defpackage.bh3;
import defpackage.bj3;
import defpackage.ch3;
import defpackage.d52;
import defpackage.dh3;
import defpackage.eb0;
import defpackage.eh3;
import defpackage.fh3;
import defpackage.g52;
import defpackage.gh3;
import defpackage.gk3;
import defpackage.hh3;
import defpackage.ih3;
import defpackage.j20;
import defpackage.k61;
import defpackage.kd2;
import defpackage.kk3;
import defpackage.le0;
import defpackage.li3;
import defpackage.lv0;
import defpackage.nk3;
import defpackage.oi3;
import defpackage.py2;
import defpackage.qc2;
import defpackage.qe0;
import defpackage.qi3;
import defpackage.qx2;
import defpackage.ra1;
import defpackage.rc2;
import defpackage.ti3;
import defpackage.ug2;
import defpackage.va1;
import defpackage.vg2;
import defpackage.vx2;
import defpackage.wf2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {
    private final ra1 o = va1.a(new lv0() { // from class: jh3
        @Override // defpackage.lv0
        public final Object invoke() {
            gk3 m0;
            m0 = WorkDatabase_Impl.m0(WorkDatabase_Impl.this);
            return m0;
        }
    });
    private final ra1 p = va1.a(new lv0() { // from class: kh3
        @Override // defpackage.lv0
        public final Object invoke() {
            qe0 g0;
            g0 = WorkDatabase_Impl.g0(WorkDatabase_Impl.this);
            return g0;
        }
    });
    private final ra1 q = va1.a(new lv0() { // from class: lh3
        @Override // defpackage.lv0
        public final Object invoke() {
            nk3 n0;
            n0 = WorkDatabase_Impl.n0(WorkDatabase_Impl.this);
            return n0;
        }
    });
    private final ra1 r = va1.a(new lv0() { // from class: mh3
        @Override // defpackage.lv0
        public final Object invoke() {
            vx2 j0;
            j0 = WorkDatabase_Impl.j0(WorkDatabase_Impl.this);
            return j0;
        }
    });
    private final ra1 s = va1.a(new lv0() { // from class: nh3
        @Override // defpackage.lv0
        public final Object invoke() {
            oi3 k0;
            k0 = WorkDatabase_Impl.k0(WorkDatabase_Impl.this);
            return k0;
        }
    });
    private final ra1 t = va1.a(new lv0() { // from class: oh3
        @Override // defpackage.lv0
        public final Object invoke() {
            ti3 l0;
            l0 = WorkDatabase_Impl.l0(WorkDatabase_Impl.this);
            return l0;
        }
    });
    private final ra1 u = va1.a(new lv0() { // from class: ph3
        @Override // defpackage.lv0
        public final Object invoke() {
            g52 h0;
            h0 = WorkDatabase_Impl.h0(WorkDatabase_Impl.this);
            return h0;
        }
    });
    private final ra1 v = va1.a(new lv0() { // from class: qh3
        @Override // defpackage.lv0
        public final Object invoke() {
            rc2 i0;
            i0 = WorkDatabase_Impl.i0(WorkDatabase_Impl.this);
            return i0;
        }
    });

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends wf2 {
        a() {
            super(24, "08b926448d86528e697981ddd30459f7", "149fd8ad55885d3fe3549a37a0163243");
        }

        @Override // defpackage.wf2
        public void a(vg2 vg2Var) {
            k61.e(vg2Var, "connection");
            ug2.a(vg2Var, "CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            ug2.a(vg2Var, "CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
            ug2.a(vg2Var, "CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
            ug2.a(vg2Var, "CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `trace_tag` TEXT, `backoff_on_system_interruptions` INTEGER, `required_network_type` INTEGER NOT NULL, `required_network_request` BLOB NOT NULL DEFAULT x'', `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
            ug2.a(vg2Var, "CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
            ug2.a(vg2Var, "CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
            ug2.a(vg2Var, "CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            ug2.a(vg2Var, "CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
            ug2.a(vg2Var, "CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            ug2.a(vg2Var, "CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            ug2.a(vg2Var, "CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
            ug2.a(vg2Var, "CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            ug2.a(vg2Var, "CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            ug2.a(vg2Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            ug2.a(vg2Var, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '08b926448d86528e697981ddd30459f7')");
        }

        @Override // defpackage.wf2
        public void b(vg2 vg2Var) {
            k61.e(vg2Var, "connection");
            ug2.a(vg2Var, "DROP TABLE IF EXISTS `Dependency`");
            ug2.a(vg2Var, "DROP TABLE IF EXISTS `WorkSpec`");
            ug2.a(vg2Var, "DROP TABLE IF EXISTS `WorkTag`");
            ug2.a(vg2Var, "DROP TABLE IF EXISTS `SystemIdInfo`");
            ug2.a(vg2Var, "DROP TABLE IF EXISTS `WorkName`");
            ug2.a(vg2Var, "DROP TABLE IF EXISTS `WorkProgress`");
            ug2.a(vg2Var, "DROP TABLE IF EXISTS `Preference`");
        }

        @Override // defpackage.wf2
        public void f(vg2 vg2Var) {
            k61.e(vg2Var, "connection");
        }

        @Override // defpackage.wf2
        public void g(vg2 vg2Var) {
            k61.e(vg2Var, "connection");
            ug2.a(vg2Var, "PRAGMA foreign_keys = ON");
            WorkDatabase_Impl.this.J(vg2Var);
        }

        @Override // defpackage.wf2
        public void h(vg2 vg2Var) {
            k61.e(vg2Var, "connection");
        }

        @Override // defpackage.wf2
        public void i(vg2 vg2Var) {
            k61.e(vg2Var, "connection");
            eb0.a(vg2Var);
        }

        @Override // defpackage.wf2
        public wf2.a j(vg2 vg2Var) {
            k61.e(vg2Var, "connection");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("work_spec_id", new py2.a("work_spec_id", "TEXT", true, 1, null, 1));
            linkedHashMap.put("prerequisite_id", new py2.a("prerequisite_id", "TEXT", true, 2, null, 1));
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(new py2.c("WorkSpec", "CASCADE", "CASCADE", j20.d("work_spec_id"), j20.d("id")));
            linkedHashSet.add(new py2.c("WorkSpec", "CASCADE", "CASCADE", j20.d("prerequisite_id"), j20.d("id")));
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            linkedHashSet2.add(new py2.d("index_Dependency_work_spec_id", false, j20.d("work_spec_id"), j20.d("ASC")));
            linkedHashSet2.add(new py2.d("index_Dependency_prerequisite_id", false, j20.d("prerequisite_id"), j20.d("ASC")));
            py2 py2Var = new py2("Dependency", linkedHashMap, linkedHashSet, linkedHashSet2);
            py2.b bVar = py2.e;
            py2 a = bVar.a(vg2Var, "Dependency");
            if (!py2Var.equals(a)) {
                return new wf2.a(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + py2Var + "\n Found:\n" + a);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("id", new py2.a("id", "TEXT", true, 1, null, 1));
            linkedHashMap2.put("state", new py2.a("state", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("worker_class_name", new py2.a("worker_class_name", "TEXT", true, 0, null, 1));
            linkedHashMap2.put("input_merger_class_name", new py2.a("input_merger_class_name", "TEXT", true, 0, null, 1));
            linkedHashMap2.put("input", new py2.a("input", "BLOB", true, 0, null, 1));
            linkedHashMap2.put("output", new py2.a("output", "BLOB", true, 0, null, 1));
            linkedHashMap2.put("initial_delay", new py2.a("initial_delay", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("interval_duration", new py2.a("interval_duration", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("flex_duration", new py2.a("flex_duration", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("run_attempt_count", new py2.a("run_attempt_count", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("backoff_policy", new py2.a("backoff_policy", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("backoff_delay_duration", new py2.a("backoff_delay_duration", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("last_enqueue_time", new py2.a("last_enqueue_time", "INTEGER", true, 0, "-1", 1));
            linkedHashMap2.put("minimum_retention_duration", new py2.a("minimum_retention_duration", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("schedule_requested_at", new py2.a("schedule_requested_at", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("run_in_foreground", new py2.a("run_in_foreground", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("out_of_quota_policy", new py2.a("out_of_quota_policy", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("period_count", new py2.a("period_count", "INTEGER", true, 0, "0", 1));
            linkedHashMap2.put("generation", new py2.a("generation", "INTEGER", true, 0, "0", 1));
            linkedHashMap2.put("next_schedule_time_override", new py2.a("next_schedule_time_override", "INTEGER", true, 0, "9223372036854775807", 1));
            linkedHashMap2.put("next_schedule_time_override_generation", new py2.a("next_schedule_time_override_generation", "INTEGER", true, 0, "0", 1));
            linkedHashMap2.put("stop_reason", new py2.a("stop_reason", "INTEGER", true, 0, "-256", 1));
            linkedHashMap2.put("trace_tag", new py2.a("trace_tag", "TEXT", false, 0, null, 1));
            linkedHashMap2.put("backoff_on_system_interruptions", new py2.a("backoff_on_system_interruptions", "INTEGER", false, 0, null, 1));
            linkedHashMap2.put("required_network_type", new py2.a("required_network_type", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("required_network_request", new py2.a("required_network_request", "BLOB", true, 0, "x''", 1));
            linkedHashMap2.put("requires_charging", new py2.a("requires_charging", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("requires_device_idle", new py2.a("requires_device_idle", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("requires_battery_not_low", new py2.a("requires_battery_not_low", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("requires_storage_not_low", new py2.a("requires_storage_not_low", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("trigger_content_update_delay", new py2.a("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("trigger_max_content_delay", new py2.a("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
            linkedHashMap2.put("content_uri_triggers", new py2.a("content_uri_triggers", "BLOB", true, 0, null, 1));
            LinkedHashSet linkedHashSet3 = new LinkedHashSet();
            LinkedHashSet linkedHashSet4 = new LinkedHashSet();
            linkedHashSet4.add(new py2.d("index_WorkSpec_schedule_requested_at", false, j20.d("schedule_requested_at"), j20.d("ASC")));
            linkedHashSet4.add(new py2.d("index_WorkSpec_last_enqueue_time", false, j20.d("last_enqueue_time"), j20.d("ASC")));
            py2 py2Var2 = new py2("WorkSpec", linkedHashMap2, linkedHashSet3, linkedHashSet4);
            py2 a2 = bVar.a(vg2Var, "WorkSpec");
            if (!py2Var2.equals(a2)) {
                return new wf2.a(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + py2Var2 + "\n Found:\n" + a2);
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("tag", new py2.a("tag", "TEXT", true, 1, null, 1));
            linkedHashMap3.put("work_spec_id", new py2.a("work_spec_id", "TEXT", true, 2, null, 1));
            LinkedHashSet linkedHashSet5 = new LinkedHashSet();
            linkedHashSet5.add(new py2.c("WorkSpec", "CASCADE", "CASCADE", j20.d("work_spec_id"), j20.d("id")));
            LinkedHashSet linkedHashSet6 = new LinkedHashSet();
            linkedHashSet6.add(new py2.d("index_WorkTag_work_spec_id", false, j20.d("work_spec_id"), j20.d("ASC")));
            py2 py2Var3 = new py2("WorkTag", linkedHashMap3, linkedHashSet5, linkedHashSet6);
            py2 a3 = bVar.a(vg2Var, "WorkTag");
            if (!py2Var3.equals(a3)) {
                return new wf2.a(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + py2Var3 + "\n Found:\n" + a3);
            }
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            linkedHashMap4.put("work_spec_id", new py2.a("work_spec_id", "TEXT", true, 1, null, 1));
            linkedHashMap4.put("generation", new py2.a("generation", "INTEGER", true, 2, "0", 1));
            linkedHashMap4.put("system_id", new py2.a("system_id", "INTEGER", true, 0, null, 1));
            LinkedHashSet linkedHashSet7 = new LinkedHashSet();
            linkedHashSet7.add(new py2.c("WorkSpec", "CASCADE", "CASCADE", j20.d("work_spec_id"), j20.d("id")));
            py2 py2Var4 = new py2("SystemIdInfo", linkedHashMap4, linkedHashSet7, new LinkedHashSet());
            py2 a4 = bVar.a(vg2Var, "SystemIdInfo");
            if (!py2Var4.equals(a4)) {
                return new wf2.a(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + py2Var4 + "\n Found:\n" + a4);
            }
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            linkedHashMap5.put("name", new py2.a("name", "TEXT", true, 1, null, 1));
            linkedHashMap5.put("work_spec_id", new py2.a("work_spec_id", "TEXT", true, 2, null, 1));
            LinkedHashSet linkedHashSet8 = new LinkedHashSet();
            linkedHashSet8.add(new py2.c("WorkSpec", "CASCADE", "CASCADE", j20.d("work_spec_id"), j20.d("id")));
            LinkedHashSet linkedHashSet9 = new LinkedHashSet();
            linkedHashSet9.add(new py2.d("index_WorkName_work_spec_id", false, j20.d("work_spec_id"), j20.d("ASC")));
            py2 py2Var5 = new py2("WorkName", linkedHashMap5, linkedHashSet8, linkedHashSet9);
            py2 a5 = bVar.a(vg2Var, "WorkName");
            if (!py2Var5.equals(a5)) {
                return new wf2.a(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + py2Var5 + "\n Found:\n" + a5);
            }
            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
            linkedHashMap6.put("work_spec_id", new py2.a("work_spec_id", "TEXT", true, 1, null, 1));
            linkedHashMap6.put("progress", new py2.a("progress", "BLOB", true, 0, null, 1));
            LinkedHashSet linkedHashSet10 = new LinkedHashSet();
            linkedHashSet10.add(new py2.c("WorkSpec", "CASCADE", "CASCADE", j20.d("work_spec_id"), j20.d("id")));
            py2 py2Var6 = new py2("WorkProgress", linkedHashMap6, linkedHashSet10, new LinkedHashSet());
            py2 a6 = bVar.a(vg2Var, "WorkProgress");
            if (!py2Var6.equals(a6)) {
                return new wf2.a(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + py2Var6 + "\n Found:\n" + a6);
            }
            LinkedHashMap linkedHashMap7 = new LinkedHashMap();
            linkedHashMap7.put("key", new py2.a("key", "TEXT", true, 1, null, 1));
            linkedHashMap7.put("long_value", new py2.a("long_value", "INTEGER", false, 0, null, 1));
            py2 py2Var7 = new py2("Preference", linkedHashMap7, new LinkedHashSet(), new LinkedHashSet());
            py2 a7 = bVar.a(vg2Var, "Preference");
            if (py2Var7.equals(a7)) {
                return new wf2.a(true, null);
            }
            return new wf2.a(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + py2Var7 + "\n Found:\n" + a7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final qe0 g0(WorkDatabase_Impl workDatabase_Impl) {
        return new qe0(workDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g52 h0(WorkDatabase_Impl workDatabase_Impl) {
        return new g52(workDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final rc2 i0(WorkDatabase_Impl workDatabase_Impl) {
        return new rc2(workDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final vx2 j0(WorkDatabase_Impl workDatabase_Impl) {
        return new vx2(workDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final oi3 k0(WorkDatabase_Impl workDatabase_Impl) {
        return new oi3(workDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ti3 l0(WorkDatabase_Impl workDatabase_Impl) {
        return new ti3(workDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final gk3 m0(WorkDatabase_Impl workDatabase_Impl) {
        return new gk3(workDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final nk3 n0(WorkDatabase_Impl workDatabase_Impl) {
        return new nk3(workDatabase_Impl);
    }

    @Override // androidx.work.impl.WorkDatabase
    public le0 R() {
        return (le0) this.p.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    public d52 S() {
        return (d52) this.u.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    public qx2 T() {
        return (qx2) this.r.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    public li3 U() {
        return (li3) this.s.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    public qi3 V() {
        return (qi3) this.t.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    public bj3 W() {
        return (bj3) this.o.getValue();
    }

    @Override // androidx.work.impl.WorkDatabase
    public kk3 X() {
        return (kk3) this.q.getValue();
    }

    @Override // defpackage.sf2
    public List j(Map map) {
        k61.e(map, "autoMigrationSpecs");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ah3());
        arrayList.add(new bh3());
        arrayList.add(new ch3());
        arrayList.add(new dh3());
        arrayList.add(new eh3());
        arrayList.add(new fh3());
        arrayList.add(new gh3());
        arrayList.add(new hh3());
        arrayList.add(new ih3());
        return arrayList;
    }

    @Override // defpackage.sf2
    protected c m() {
        return new c(this, new LinkedHashMap(), new LinkedHashMap(), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.sf2
    /* renamed from: p0, reason: merged with bridge method [inline-methods] */
    public wf2 n() {
        return new a();
    }

    @Override // defpackage.sf2
    public Set x() {
        return new LinkedHashSet();
    }

    @Override // defpackage.sf2
    protected Map z() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(kd2.b(bj3.class), gk3.d.a());
        linkedHashMap.put(kd2.b(le0.class), qe0.c.a());
        linkedHashMap.put(kd2.b(kk3.class), nk3.c.a());
        linkedHashMap.put(kd2.b(qx2.class), vx2.c.a());
        linkedHashMap.put(kd2.b(li3.class), oi3.c.a());
        linkedHashMap.put(kd2.b(qi3.class), ti3.c.a());
        linkedHashMap.put(kd2.b(d52.class), g52.c.a());
        linkedHashMap.put(kd2.b(qc2.class), rc2.b.a());
        return linkedHashMap;
    }
}
