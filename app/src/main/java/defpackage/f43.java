package defpackage;

import android.database.Cursor;
import defpackage.a43;
import defpackage.z23;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class f43 implements b43 {
    private final t52 a;
    private final si0 b;
    private final ri0 c;
    private final ze2 d;
    private final ze2 e;
    private final ze2 f;
    private final ze2 g;
    private final ze2 h;
    private final ze2 i;
    private final ze2 j;
    private final ze2 k;
    private final ze2 l;
    private final ze2 m;
    private final ze2 n;
    private final ze2 o;
    private final ze2 p;
    private final ze2 q;
    private final ze2 r;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends ze2 {
        a(t52 t52Var) {
            super(t52Var);
        }

        @Override // defpackage.ze2
        public String e() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b extends ze2 {
        b(t52 t52Var) {
            super(t52Var);
        }

        @Override // defpackage.ze2
        public String e() {
            return "UPDATE workspec SET next_schedule_time_override=? WHERE id=?";
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c extends ze2 {
        c(t52 t52Var) {
            super(t52Var);
        }

        @Override // defpackage.ze2
        public String e() {
            return "UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)";
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class d extends ze2 {
        d(t52 t52Var) {
            super(t52Var);
        }

        @Override // defpackage.ze2
        public String e() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class e extends ze2 {
        e(t52 t52Var) {
            super(t52Var);
        }

        @Override // defpackage.ze2
        public String e() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class f extends ze2 {
        f(t52 t52Var) {
            super(t52Var);
        }

        @Override // defpackage.ze2
        public String e() {
            return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class g extends ze2 {
        g(t52 t52Var) {
            super(t52Var);
        }

        @Override // defpackage.ze2
        public String e() {
            return "UPDATE workspec SET generation=generation+1 WHERE id=?";
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class h extends ze2 {
        h(t52 t52Var) {
            super(t52Var);
        }

        @Override // defpackage.ze2
        public String e() {
            return "UPDATE workspec SET stop_reason=? WHERE id=?";
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class i extends si0 {
        i(t52 t52Var) {
            super(t52Var);
        }

        @Override // defpackage.ze2
        protected String e() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`trace_tag`,`required_network_type`,`required_network_request`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.si0
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void i(lk2 lk2Var, a43 a43Var) {
            lk2Var.p(1, a43Var.a);
            m43 m43Var = m43.a;
            lk2Var.A(2, m43.k(a43Var.b));
            lk2Var.p(3, a43Var.c);
            lk2Var.p(4, a43Var.d);
            lk2Var.G(5, androidx.work.b.i(a43Var.e));
            lk2Var.G(6, androidx.work.b.i(a43Var.f));
            lk2Var.A(7, a43Var.g);
            lk2Var.A(8, a43Var.h);
            lk2Var.A(9, a43Var.i);
            lk2Var.A(10, a43Var.k);
            lk2Var.A(11, m43.a(a43Var.l));
            lk2Var.A(12, a43Var.m);
            lk2Var.A(13, a43Var.n);
            lk2Var.A(14, a43Var.o);
            lk2Var.A(15, a43Var.p);
            lk2Var.A(16, a43Var.q ? 1L : 0L);
            lk2Var.A(17, m43.i(a43Var.r));
            lk2Var.A(18, a43Var.i());
            lk2Var.A(19, a43Var.f());
            lk2Var.A(20, a43Var.g());
            lk2Var.A(21, a43Var.h());
            lk2Var.A(22, a43Var.j());
            if (a43Var.k() == null) {
                lk2Var.O(23);
            } else {
                lk2Var.p(23, a43Var.k());
            }
            q50 q50Var = a43Var.j;
            lk2Var.A(24, m43.h(q50Var.f()));
            lk2Var.G(25, m43.c(q50Var.e()));
            lk2Var.A(26, q50Var.i() ? 1L : 0L);
            lk2Var.A(27, q50Var.j() ? 1L : 0L);
            lk2Var.A(28, q50Var.h() ? 1L : 0L);
            lk2Var.A(29, q50Var.k() ? 1L : 0L);
            lk2Var.A(30, q50Var.b());
            lk2Var.A(31, q50Var.a());
            lk2Var.G(32, m43.j(q50Var.c()));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class j implements Callable {
        final /* synthetic */ w52 a;

        j(w52 w52Var) {
            this.a = w52Var;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public List call() {
            f43.this.a.e();
            try {
                Cursor b = r90.b(f43.this.a, this.a, true, null);
                try {
                    HashMap hashMap = new HashMap();
                    HashMap hashMap2 = new HashMap();
                    while (b.moveToNext()) {
                        String string = b.getString(0);
                        if (!hashMap.containsKey(string)) {
                            hashMap.put(string, new ArrayList());
                        }
                        String string2 = b.getString(0);
                        if (!hashMap2.containsKey(string2)) {
                            hashMap2.put(string2, new ArrayList());
                        }
                    }
                    b.moveToPosition(-1);
                    f43.this.E(hashMap);
                    f43.this.D(hashMap2);
                    ArrayList arrayList = new ArrayList(b.getCount());
                    while (b.moveToNext()) {
                        String string3 = b.getString(0);
                        z23.c g = m43.g(b.getInt(1));
                        androidx.work.b b2 = androidx.work.b.b(b.getBlob(2));
                        int i = b.getInt(3);
                        int i2 = b.getInt(4);
                        arrayList.add(new a43.c(string3, g, b2, b.getLong(14), b.getLong(15), b.getLong(16), new q50(m43.l(b.getBlob(6)), m43.e(b.getInt(5)), b.getInt(7) != 0, b.getInt(8) != 0, b.getInt(9) != 0, b.getInt(10) != 0, b.getLong(11), b.getLong(12), m43.b(b.getBlob(13))), i, m43.d(b.getInt(17)), b.getLong(18), b.getLong(19), b.getInt(20), i2, b.getLong(21), b.getInt(22), (ArrayList) hashMap.get(b.getString(0)), (ArrayList) hashMap2.get(b.getString(0))));
                    }
                    f43.this.a.D();
                    b.close();
                    return arrayList;
                } catch (Throwable th) {
                    b.close();
                    throw th;
                }
            } finally {
                f43.this.a.i();
            }
        }

        protected void finalize() {
            this.a.g();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class k implements Callable {
        final /* synthetic */ w52 a;

        k(w52 w52Var) {
            this.a = w52Var;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() {
            Boolean bool;
            Cursor b = r90.b(f43.this.a, this.a, false, null);
            try {
                if (b.moveToFirst()) {
                    bool = Boolean.valueOf(b.getInt(0) != 0);
                } else {
                    bool = Boolean.FALSE;
                }
                b.close();
                return bool;
            } catch (Throwable th) {
                b.close();
                throw th;
            }
        }

        protected void finalize() {
            this.a.g();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class l extends ri0 {
        l(t52 t52Var) {
            super(t52Var);
        }

        @Override // defpackage.ze2
        protected String e() {
            return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`trace_tag` = ?,`required_network_type` = ?,`required_network_request` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class m extends ze2 {
        m(t52 t52Var) {
            super(t52Var);
        }

        @Override // defpackage.ze2
        public String e() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class n extends ze2 {
        n(t52 t52Var) {
            super(t52Var);
        }

        @Override // defpackage.ze2
        public String e() {
            return "UPDATE workspec SET state=? WHERE id=?";
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class o extends ze2 {
        o(t52 t52Var) {
            super(t52Var);
        }

        @Override // defpackage.ze2
        public String e() {
            return "UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?";
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class p extends ze2 {
        p(t52 t52Var) {
            super(t52Var);
        }

        @Override // defpackage.ze2
        public String e() {
            return "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class q extends ze2 {
        q(t52 t52Var) {
            super(t52Var);
        }

        @Override // defpackage.ze2
        public String e() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class r extends ze2 {
        r(t52 t52Var) {
            super(t52Var);
        }

        @Override // defpackage.ze2
        public String e() {
            return "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class s extends ze2 {
        s(t52 t52Var) {
            super(t52Var);
        }

        @Override // defpackage.ze2
        public String e() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    public f43(t52 t52Var) {
        this.a = t52Var;
        this.b = new i(t52Var);
        this.c = new l(t52Var);
        this.d = new m(t52Var);
        this.e = new n(t52Var);
        this.f = new o(t52Var);
        this.g = new p(t52Var);
        this.h = new q(t52Var);
        this.i = new r(t52Var);
        this.j = new s(t52Var);
        this.k = new a(t52Var);
        this.l = new b(t52Var);
        this.m = new c(t52Var);
        this.n = new d(t52Var);
        this.o = new e(t52Var);
        this.p = new f(t52Var);
        this.q = new g(t52Var);
        this.r = new h(t52Var);
    }

    public static /* synthetic */ qu2 B(f43 f43Var, HashMap hashMap) {
        f43Var.D(hashMap);
        return qu2.a;
    }

    public static /* synthetic */ qu2 C(f43 f43Var, HashMap hashMap) {
        f43Var.E(hashMap);
        return qu2.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(HashMap hashMap) {
        Set keySet = hashMap.keySet();
        if (keySet.isEmpty()) {
            return;
        }
        if (hashMap.size() > 999) {
            y32.a(hashMap, true, new lr0() { // from class: e43
                @Override // defpackage.lr0
                public final Object g(Object obj) {
                    return f43.B(f43.this, (HashMap) obj);
                }
            });
            return;
        }
        StringBuilder b2 = vi2.b();
        b2.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size = keySet.size();
        vi2.a(b2, size);
        b2.append(")");
        w52 c2 = w52.c(b2.toString(), size);
        Iterator it = keySet.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            c2.p(i2, (String) it.next());
            i2++;
        }
        Cursor b3 = r90.b(this.a, c2, false, null);
        try {
            int d2 = d90.d(b3, "work_spec_id");
            if (d2 == -1) {
                return;
            }
            while (b3.moveToNext()) {
                ArrayList arrayList = (ArrayList) hashMap.get(b3.getString(d2));
                if (arrayList != null) {
                    arrayList.add(androidx.work.b.b(b3.getBlob(0)));
                }
            }
        } finally {
            b3.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(HashMap hashMap) {
        Set keySet = hashMap.keySet();
        if (keySet.isEmpty()) {
            return;
        }
        if (hashMap.size() > 999) {
            y32.a(hashMap, true, new lr0() { // from class: d43
                @Override // defpackage.lr0
                public final Object g(Object obj) {
                    return f43.C(f43.this, (HashMap) obj);
                }
            });
            return;
        }
        StringBuilder b2 = vi2.b();
        b2.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size = keySet.size();
        vi2.a(b2, size);
        b2.append(")");
        w52 c2 = w52.c(b2.toString(), size);
        Iterator it = keySet.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            c2.p(i2, (String) it.next());
            i2++;
        }
        Cursor b3 = r90.b(this.a, c2, false, null);
        try {
            int d2 = d90.d(b3, "work_spec_id");
            if (d2 == -1) {
                return;
            }
            while (b3.moveToNext()) {
                ArrayList arrayList = (ArrayList) hashMap.get(b3.getString(d2));
                if (arrayList != null) {
                    arrayList.add(b3.getString(0));
                }
            }
        } finally {
            b3.close();
        }
    }

    public static List I() {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.b43
    public int A() {
        this.a.d();
        lk2 b2 = this.o.b();
        try {
            this.a.e();
            try {
                int t = b2.t();
                this.a.D();
                return t;
            } finally {
                this.a.i();
            }
        } finally {
            this.o.h(b2);
        }
    }

    @Override // defpackage.b43
    public void a(String str) {
        this.a.d();
        lk2 b2 = this.d.b();
        b2.p(1, str);
        try {
            this.a.e();
            try {
                b2.t();
                this.a.D();
            } finally {
                this.a.i();
            }
        } finally {
            this.d.h(b2);
        }
    }

    @Override // defpackage.b43
    public void b(String str) {
        this.a.d();
        lk2 b2 = this.g.b();
        b2.p(1, str);
        try {
            this.a.e();
            try {
                b2.t();
                this.a.D();
            } finally {
                this.a.i();
            }
        } finally {
            this.g.h(b2);
        }
    }

    @Override // defpackage.b43
    public int c(String str, long j2) {
        this.a.d();
        lk2 b2 = this.n.b();
        b2.A(1, j2);
        b2.p(2, str);
        try {
            this.a.e();
            try {
                int t = b2.t();
                this.a.D();
                return t;
            } finally {
                this.a.i();
            }
        } finally {
            this.n.h(b2);
        }
    }

    @Override // defpackage.b43
    public List d(String str) {
        w52 c2 = w52.c("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        c2.p(1, str);
        this.a.d();
        Cursor b2 = r90.b(this.a, c2, false, null);
        try {
            ArrayList arrayList = new ArrayList(b2.getCount());
            while (b2.moveToNext()) {
                arrayList.add(new a43.b(b2.getString(0), m43.g(b2.getInt(1))));
            }
            return arrayList;
        } finally {
            b2.close();
            c2.g();
        }
    }

    @Override // defpackage.b43
    public vn0 e() {
        return androidx.room.a.a(this.a, false, new String[]{"workspec"}, new k(w52.c("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0)));
    }

    @Override // defpackage.b43
    public List f(long j2) {
        w52 w52Var;
        w52 c2 = w52.c("SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC", 1);
        c2.A(1, j2);
        this.a.d();
        Cursor b2 = r90.b(this.a, c2, false, null);
        try {
            int e2 = d90.e(b2, "id");
            int e3 = d90.e(b2, "state");
            int e4 = d90.e(b2, "worker_class_name");
            int e5 = d90.e(b2, "input_merger_class_name");
            int e6 = d90.e(b2, "input");
            int e7 = d90.e(b2, "output");
            int e8 = d90.e(b2, "initial_delay");
            int e9 = d90.e(b2, "interval_duration");
            int e10 = d90.e(b2, "flex_duration");
            int e11 = d90.e(b2, "run_attempt_count");
            int e12 = d90.e(b2, "backoff_policy");
            int e13 = d90.e(b2, "backoff_delay_duration");
            int e14 = d90.e(b2, "last_enqueue_time");
            int e15 = d90.e(b2, "minimum_retention_duration");
            w52Var = c2;
            try {
                int e16 = d90.e(b2, "schedule_requested_at");
                int e17 = d90.e(b2, "run_in_foreground");
                int e18 = d90.e(b2, "out_of_quota_policy");
                int e19 = d90.e(b2, "period_count");
                int e20 = d90.e(b2, "generation");
                int e21 = d90.e(b2, "next_schedule_time_override");
                int e22 = d90.e(b2, "next_schedule_time_override_generation");
                int e23 = d90.e(b2, "stop_reason");
                int e24 = d90.e(b2, "trace_tag");
                int e25 = d90.e(b2, "required_network_type");
                int e26 = d90.e(b2, "required_network_request");
                int e27 = d90.e(b2, "requires_charging");
                int e28 = d90.e(b2, "requires_device_idle");
                int e29 = d90.e(b2, "requires_battery_not_low");
                int e30 = d90.e(b2, "requires_storage_not_low");
                int e31 = d90.e(b2, "trigger_content_update_delay");
                int e32 = d90.e(b2, "trigger_max_content_delay");
                int e33 = d90.e(b2, "content_uri_triggers");
                int i2 = e15;
                ArrayList arrayList = new ArrayList(b2.getCount());
                while (b2.moveToNext()) {
                    String string = b2.getString(e2);
                    z23.c g2 = m43.g(b2.getInt(e3));
                    String string2 = b2.getString(e4);
                    String string3 = b2.getString(e5);
                    androidx.work.b b3 = androidx.work.b.b(b2.getBlob(e6));
                    androidx.work.b b4 = androidx.work.b.b(b2.getBlob(e7));
                    long j3 = b2.getLong(e8);
                    long j4 = b2.getLong(e9);
                    long j5 = b2.getLong(e10);
                    int i3 = b2.getInt(e11);
                    ob d2 = m43.d(b2.getInt(e12));
                    long j6 = b2.getLong(e13);
                    long j7 = b2.getLong(e14);
                    int i4 = i2;
                    long j8 = b2.getLong(i4);
                    int i5 = e2;
                    int i6 = e16;
                    long j9 = b2.getLong(i6);
                    e16 = i6;
                    int i7 = e17;
                    boolean z = b2.getInt(i7) != 0;
                    e17 = i7;
                    int i8 = e18;
                    js1 f2 = m43.f(b2.getInt(i8));
                    e18 = i8;
                    int i9 = e19;
                    int i10 = b2.getInt(i9);
                    e19 = i9;
                    int i11 = e20;
                    int i12 = b2.getInt(i11);
                    e20 = i11;
                    int i13 = e21;
                    long j10 = b2.getLong(i13);
                    e21 = i13;
                    int i14 = e22;
                    int i15 = b2.getInt(i14);
                    e22 = i14;
                    int i16 = e23;
                    int i17 = b2.getInt(i16);
                    e23 = i16;
                    int i18 = e24;
                    String string4 = b2.isNull(i18) ? null : b2.getString(i18);
                    e24 = i18;
                    int i19 = e25;
                    mn1 e34 = m43.e(b2.getInt(i19));
                    e25 = i19;
                    int i20 = e26;
                    dn1 l2 = m43.l(b2.getBlob(i20));
                    e26 = i20;
                    int i21 = e27;
                    boolean z2 = b2.getInt(i21) != 0;
                    e27 = i21;
                    int i22 = e28;
                    boolean z3 = b2.getInt(i22) != 0;
                    e28 = i22;
                    int i23 = e29;
                    boolean z4 = b2.getInt(i23) != 0;
                    e29 = i23;
                    int i24 = e30;
                    boolean z5 = b2.getInt(i24) != 0;
                    e30 = i24;
                    int i25 = e31;
                    long j11 = b2.getLong(i25);
                    e31 = i25;
                    int i26 = e32;
                    long j12 = b2.getLong(i26);
                    e32 = i26;
                    int i27 = e33;
                    e33 = i27;
                    arrayList.add(new a43(string, g2, string2, string3, b3, b4, j3, j4, j5, new q50(l2, e34, z2, z3, z4, z5, j11, j12, m43.b(b2.getBlob(i27))), i3, d2, j6, j7, j8, j9, z, f2, i10, i12, j10, i15, i17, string4));
                    e2 = i5;
                    i2 = i4;
                }
                b2.close();
                w52Var.g();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                b2.close();
                w52Var.g();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            w52Var = c2;
        }
    }

    @Override // defpackage.b43
    public List g(int i2) {
        w52 w52Var;
        w52 c2 = w52.c("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))", 1);
        c2.A(1, i2);
        this.a.d();
        Cursor b2 = r90.b(this.a, c2, false, null);
        try {
            int e2 = d90.e(b2, "id");
            int e3 = d90.e(b2, "state");
            int e4 = d90.e(b2, "worker_class_name");
            int e5 = d90.e(b2, "input_merger_class_name");
            int e6 = d90.e(b2, "input");
            int e7 = d90.e(b2, "output");
            int e8 = d90.e(b2, "initial_delay");
            int e9 = d90.e(b2, "interval_duration");
            int e10 = d90.e(b2, "flex_duration");
            int e11 = d90.e(b2, "run_attempt_count");
            int e12 = d90.e(b2, "backoff_policy");
            int e13 = d90.e(b2, "backoff_delay_duration");
            int e14 = d90.e(b2, "last_enqueue_time");
            int e15 = d90.e(b2, "minimum_retention_duration");
            w52Var = c2;
            try {
                int e16 = d90.e(b2, "schedule_requested_at");
                int e17 = d90.e(b2, "run_in_foreground");
                int e18 = d90.e(b2, "out_of_quota_policy");
                int e19 = d90.e(b2, "period_count");
                int e20 = d90.e(b2, "generation");
                int e21 = d90.e(b2, "next_schedule_time_override");
                int e22 = d90.e(b2, "next_schedule_time_override_generation");
                int e23 = d90.e(b2, "stop_reason");
                int e24 = d90.e(b2, "trace_tag");
                int e25 = d90.e(b2, "required_network_type");
                int e26 = d90.e(b2, "required_network_request");
                int e27 = d90.e(b2, "requires_charging");
                int e28 = d90.e(b2, "requires_device_idle");
                int e29 = d90.e(b2, "requires_battery_not_low");
                int e30 = d90.e(b2, "requires_storage_not_low");
                int e31 = d90.e(b2, "trigger_content_update_delay");
                int e32 = d90.e(b2, "trigger_max_content_delay");
                int e33 = d90.e(b2, "content_uri_triggers");
                int i3 = e15;
                ArrayList arrayList = new ArrayList(b2.getCount());
                while (b2.moveToNext()) {
                    String string = b2.getString(e2);
                    z23.c g2 = m43.g(b2.getInt(e3));
                    String string2 = b2.getString(e4);
                    String string3 = b2.getString(e5);
                    androidx.work.b b3 = androidx.work.b.b(b2.getBlob(e6));
                    androidx.work.b b4 = androidx.work.b.b(b2.getBlob(e7));
                    long j2 = b2.getLong(e8);
                    long j3 = b2.getLong(e9);
                    long j4 = b2.getLong(e10);
                    int i4 = b2.getInt(e11);
                    ob d2 = m43.d(b2.getInt(e12));
                    long j5 = b2.getLong(e13);
                    long j6 = b2.getLong(e14);
                    int i5 = i3;
                    long j7 = b2.getLong(i5);
                    int i6 = e2;
                    int i7 = e16;
                    long j8 = b2.getLong(i7);
                    e16 = i7;
                    int i8 = e17;
                    boolean z = b2.getInt(i8) != 0;
                    e17 = i8;
                    int i9 = e18;
                    js1 f2 = m43.f(b2.getInt(i9));
                    e18 = i9;
                    int i10 = e19;
                    int i11 = b2.getInt(i10);
                    e19 = i10;
                    int i12 = e20;
                    int i13 = b2.getInt(i12);
                    e20 = i12;
                    int i14 = e21;
                    long j9 = b2.getLong(i14);
                    e21 = i14;
                    int i15 = e22;
                    int i16 = b2.getInt(i15);
                    e22 = i15;
                    int i17 = e23;
                    int i18 = b2.getInt(i17);
                    e23 = i17;
                    int i19 = e24;
                    String string4 = b2.isNull(i19) ? null : b2.getString(i19);
                    e24 = i19;
                    int i20 = e25;
                    mn1 e34 = m43.e(b2.getInt(i20));
                    e25 = i20;
                    int i21 = e26;
                    dn1 l2 = m43.l(b2.getBlob(i21));
                    e26 = i21;
                    int i22 = e27;
                    boolean z2 = b2.getInt(i22) != 0;
                    e27 = i22;
                    int i23 = e28;
                    boolean z3 = b2.getInt(i23) != 0;
                    e28 = i23;
                    int i24 = e29;
                    boolean z4 = b2.getInt(i24) != 0;
                    e29 = i24;
                    int i25 = e30;
                    boolean z5 = b2.getInt(i25) != 0;
                    e30 = i25;
                    int i26 = e31;
                    long j10 = b2.getLong(i26);
                    e31 = i26;
                    int i27 = e32;
                    long j11 = b2.getLong(i27);
                    e32 = i27;
                    int i28 = e33;
                    e33 = i28;
                    arrayList.add(new a43(string, g2, string2, string3, b3, b4, j2, j3, j4, new q50(l2, e34, z2, z3, z4, z5, j10, j11, m43.b(b2.getBlob(i28))), i4, d2, j5, j6, j7, j8, z, f2, i11, i13, j9, i16, i18, string4));
                    e2 = i6;
                    i3 = i5;
                }
                b2.close();
                w52Var.g();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                b2.close();
                w52Var.g();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            w52Var = c2;
        }
    }

    @Override // defpackage.b43
    public void h(String str, int i2) {
        this.a.d();
        lk2 b2 = this.r.b();
        b2.A(1, i2);
        b2.p(2, str);
        try {
            this.a.e();
            try {
                b2.t();
                this.a.D();
            } finally {
                this.a.i();
            }
        } finally {
            this.r.h(b2);
        }
    }

    @Override // defpackage.b43
    public int i(z23.c cVar, String str) {
        this.a.d();
        lk2 b2 = this.e.b();
        b2.A(1, m43.k(cVar));
        b2.p(2, str);
        try {
            this.a.e();
            try {
                int t = b2.t();
                this.a.D();
                return t;
            } finally {
                this.a.i();
            }
        } finally {
            this.e.h(b2);
        }
    }

    @Override // defpackage.b43
    public List j() {
        w52 w52Var;
        w52 c2 = w52.c("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.a.d();
        Cursor b2 = r90.b(this.a, c2, false, null);
        try {
            int e2 = d90.e(b2, "id");
            int e3 = d90.e(b2, "state");
            int e4 = d90.e(b2, "worker_class_name");
            int e5 = d90.e(b2, "input_merger_class_name");
            int e6 = d90.e(b2, "input");
            int e7 = d90.e(b2, "output");
            int e8 = d90.e(b2, "initial_delay");
            int e9 = d90.e(b2, "interval_duration");
            int e10 = d90.e(b2, "flex_duration");
            int e11 = d90.e(b2, "run_attempt_count");
            int e12 = d90.e(b2, "backoff_policy");
            int e13 = d90.e(b2, "backoff_delay_duration");
            int e14 = d90.e(b2, "last_enqueue_time");
            int e15 = d90.e(b2, "minimum_retention_duration");
            w52Var = c2;
            try {
                int e16 = d90.e(b2, "schedule_requested_at");
                int e17 = d90.e(b2, "run_in_foreground");
                int e18 = d90.e(b2, "out_of_quota_policy");
                int e19 = d90.e(b2, "period_count");
                int e20 = d90.e(b2, "generation");
                int e21 = d90.e(b2, "next_schedule_time_override");
                int e22 = d90.e(b2, "next_schedule_time_override_generation");
                int e23 = d90.e(b2, "stop_reason");
                int e24 = d90.e(b2, "trace_tag");
                int e25 = d90.e(b2, "required_network_type");
                int e26 = d90.e(b2, "required_network_request");
                int e27 = d90.e(b2, "requires_charging");
                int e28 = d90.e(b2, "requires_device_idle");
                int e29 = d90.e(b2, "requires_battery_not_low");
                int e30 = d90.e(b2, "requires_storage_not_low");
                int e31 = d90.e(b2, "trigger_content_update_delay");
                int e32 = d90.e(b2, "trigger_max_content_delay");
                int e33 = d90.e(b2, "content_uri_triggers");
                int i2 = e15;
                ArrayList arrayList = new ArrayList(b2.getCount());
                while (b2.moveToNext()) {
                    String string = b2.getString(e2);
                    z23.c g2 = m43.g(b2.getInt(e3));
                    String string2 = b2.getString(e4);
                    String string3 = b2.getString(e5);
                    androidx.work.b b3 = androidx.work.b.b(b2.getBlob(e6));
                    androidx.work.b b4 = androidx.work.b.b(b2.getBlob(e7));
                    long j2 = b2.getLong(e8);
                    long j3 = b2.getLong(e9);
                    long j4 = b2.getLong(e10);
                    int i3 = b2.getInt(e11);
                    ob d2 = m43.d(b2.getInt(e12));
                    long j5 = b2.getLong(e13);
                    long j6 = b2.getLong(e14);
                    int i4 = i2;
                    long j7 = b2.getLong(i4);
                    int i5 = e2;
                    int i6 = e16;
                    long j8 = b2.getLong(i6);
                    e16 = i6;
                    int i7 = e17;
                    boolean z = b2.getInt(i7) != 0;
                    e17 = i7;
                    int i8 = e18;
                    js1 f2 = m43.f(b2.getInt(i8));
                    e18 = i8;
                    int i9 = e19;
                    int i10 = b2.getInt(i9);
                    e19 = i9;
                    int i11 = e20;
                    int i12 = b2.getInt(i11);
                    e20 = i11;
                    int i13 = e21;
                    long j9 = b2.getLong(i13);
                    e21 = i13;
                    int i14 = e22;
                    int i15 = b2.getInt(i14);
                    e22 = i14;
                    int i16 = e23;
                    int i17 = b2.getInt(i16);
                    e23 = i16;
                    int i18 = e24;
                    String string4 = b2.isNull(i18) ? null : b2.getString(i18);
                    e24 = i18;
                    int i19 = e25;
                    mn1 e34 = m43.e(b2.getInt(i19));
                    e25 = i19;
                    int i20 = e26;
                    dn1 l2 = m43.l(b2.getBlob(i20));
                    e26 = i20;
                    int i21 = e27;
                    boolean z2 = b2.getInt(i21) != 0;
                    e27 = i21;
                    int i22 = e28;
                    boolean z3 = b2.getInt(i22) != 0;
                    e28 = i22;
                    int i23 = e29;
                    boolean z4 = b2.getInt(i23) != 0;
                    e29 = i23;
                    int i24 = e30;
                    boolean z5 = b2.getInt(i24) != 0;
                    e30 = i24;
                    int i25 = e31;
                    long j10 = b2.getLong(i25);
                    e31 = i25;
                    int i26 = e32;
                    long j11 = b2.getLong(i26);
                    e32 = i26;
                    int i27 = e33;
                    e33 = i27;
                    arrayList.add(new a43(string, g2, string2, string3, b3, b4, j2, j3, j4, new q50(l2, e34, z2, z3, z4, z5, j10, j11, m43.b(b2.getBlob(i27))), i3, d2, j5, j6, j7, j8, z, f2, i10, i12, j9, i15, i17, string4));
                    e2 = i5;
                    i2 = i4;
                }
                b2.close();
                w52Var.g();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                b2.close();
                w52Var.g();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            w52Var = c2;
        }
    }

    @Override // defpackage.b43
    public void k(String str, androidx.work.b bVar) {
        this.a.d();
        lk2 b2 = this.h.b();
        b2.G(1, androidx.work.b.i(bVar));
        b2.p(2, str);
        try {
            this.a.e();
            try {
                b2.t();
                this.a.D();
            } finally {
                this.a.i();
            }
        } finally {
            this.h.h(b2);
        }
    }

    @Override // defpackage.b43
    public void l(String str, long j2) {
        this.a.d();
        lk2 b2 = this.i.b();
        b2.A(1, j2);
        b2.p(2, str);
        try {
            this.a.e();
            try {
                b2.t();
                this.a.D();
            } finally {
                this.a.i();
            }
        } finally {
            this.i.h(b2);
        }
    }

    @Override // defpackage.b43
    public List m() {
        w52 w52Var;
        w52 c2 = w52.c("SELECT * FROM workspec WHERE state=1", 0);
        this.a.d();
        Cursor b2 = r90.b(this.a, c2, false, null);
        try {
            int e2 = d90.e(b2, "id");
            int e3 = d90.e(b2, "state");
            int e4 = d90.e(b2, "worker_class_name");
            int e5 = d90.e(b2, "input_merger_class_name");
            int e6 = d90.e(b2, "input");
            int e7 = d90.e(b2, "output");
            int e8 = d90.e(b2, "initial_delay");
            int e9 = d90.e(b2, "interval_duration");
            int e10 = d90.e(b2, "flex_duration");
            int e11 = d90.e(b2, "run_attempt_count");
            int e12 = d90.e(b2, "backoff_policy");
            int e13 = d90.e(b2, "backoff_delay_duration");
            int e14 = d90.e(b2, "last_enqueue_time");
            int e15 = d90.e(b2, "minimum_retention_duration");
            w52Var = c2;
            try {
                int e16 = d90.e(b2, "schedule_requested_at");
                int e17 = d90.e(b2, "run_in_foreground");
                int e18 = d90.e(b2, "out_of_quota_policy");
                int e19 = d90.e(b2, "period_count");
                int e20 = d90.e(b2, "generation");
                int e21 = d90.e(b2, "next_schedule_time_override");
                int e22 = d90.e(b2, "next_schedule_time_override_generation");
                int e23 = d90.e(b2, "stop_reason");
                int e24 = d90.e(b2, "trace_tag");
                int e25 = d90.e(b2, "required_network_type");
                int e26 = d90.e(b2, "required_network_request");
                int e27 = d90.e(b2, "requires_charging");
                int e28 = d90.e(b2, "requires_device_idle");
                int e29 = d90.e(b2, "requires_battery_not_low");
                int e30 = d90.e(b2, "requires_storage_not_low");
                int e31 = d90.e(b2, "trigger_content_update_delay");
                int e32 = d90.e(b2, "trigger_max_content_delay");
                int e33 = d90.e(b2, "content_uri_triggers");
                int i2 = e15;
                ArrayList arrayList = new ArrayList(b2.getCount());
                while (b2.moveToNext()) {
                    String string = b2.getString(e2);
                    z23.c g2 = m43.g(b2.getInt(e3));
                    String string2 = b2.getString(e4);
                    String string3 = b2.getString(e5);
                    androidx.work.b b3 = androidx.work.b.b(b2.getBlob(e6));
                    androidx.work.b b4 = androidx.work.b.b(b2.getBlob(e7));
                    long j2 = b2.getLong(e8);
                    long j3 = b2.getLong(e9);
                    long j4 = b2.getLong(e10);
                    int i3 = b2.getInt(e11);
                    ob d2 = m43.d(b2.getInt(e12));
                    long j5 = b2.getLong(e13);
                    long j6 = b2.getLong(e14);
                    int i4 = i2;
                    long j7 = b2.getLong(i4);
                    int i5 = e2;
                    int i6 = e16;
                    long j8 = b2.getLong(i6);
                    e16 = i6;
                    int i7 = e17;
                    boolean z = b2.getInt(i7) != 0;
                    e17 = i7;
                    int i8 = e18;
                    js1 f2 = m43.f(b2.getInt(i8));
                    e18 = i8;
                    int i9 = e19;
                    int i10 = b2.getInt(i9);
                    e19 = i9;
                    int i11 = e20;
                    int i12 = b2.getInt(i11);
                    e20 = i11;
                    int i13 = e21;
                    long j9 = b2.getLong(i13);
                    e21 = i13;
                    int i14 = e22;
                    int i15 = b2.getInt(i14);
                    e22 = i14;
                    int i16 = e23;
                    int i17 = b2.getInt(i16);
                    e23 = i16;
                    int i18 = e24;
                    String string4 = b2.isNull(i18) ? null : b2.getString(i18);
                    e24 = i18;
                    int i19 = e25;
                    mn1 e34 = m43.e(b2.getInt(i19));
                    e25 = i19;
                    int i20 = e26;
                    dn1 l2 = m43.l(b2.getBlob(i20));
                    e26 = i20;
                    int i21 = e27;
                    boolean z2 = b2.getInt(i21) != 0;
                    e27 = i21;
                    int i22 = e28;
                    boolean z3 = b2.getInt(i22) != 0;
                    e28 = i22;
                    int i23 = e29;
                    boolean z4 = b2.getInt(i23) != 0;
                    e29 = i23;
                    int i24 = e30;
                    boolean z5 = b2.getInt(i24) != 0;
                    e30 = i24;
                    int i25 = e31;
                    long j10 = b2.getLong(i25);
                    e31 = i25;
                    int i26 = e32;
                    long j11 = b2.getLong(i26);
                    e32 = i26;
                    int i27 = e33;
                    e33 = i27;
                    arrayList.add(new a43(string, g2, string2, string3, b3, b4, j2, j3, j4, new q50(l2, e34, z2, z3, z4, z5, j10, j11, m43.b(b2.getBlob(i27))), i3, d2, j5, j6, j7, j8, z, f2, i10, i12, j9, i15, i17, string4));
                    e2 = i5;
                    i2 = i4;
                }
                b2.close();
                w52Var.g();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                b2.close();
                w52Var.g();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            w52Var = c2;
        }
    }

    @Override // defpackage.b43
    public List n(String str) {
        w52 c2 = w52.c("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        c2.p(1, str);
        this.a.d();
        Cursor b2 = r90.b(this.a, c2, false, null);
        try {
            ArrayList arrayList = new ArrayList(b2.getCount());
            while (b2.moveToNext()) {
                arrayList.add(b2.getString(0));
            }
            return arrayList;
        } finally {
            b2.close();
            c2.g();
        }
    }

    @Override // defpackage.b43
    public List o() {
        w52 w52Var;
        w52 c2 = w52.c("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time", 0);
        this.a.d();
        Cursor b2 = r90.b(this.a, c2, false, null);
        try {
            int e2 = d90.e(b2, "id");
            int e3 = d90.e(b2, "state");
            int e4 = d90.e(b2, "worker_class_name");
            int e5 = d90.e(b2, "input_merger_class_name");
            int e6 = d90.e(b2, "input");
            int e7 = d90.e(b2, "output");
            int e8 = d90.e(b2, "initial_delay");
            int e9 = d90.e(b2, "interval_duration");
            int e10 = d90.e(b2, "flex_duration");
            int e11 = d90.e(b2, "run_attempt_count");
            int e12 = d90.e(b2, "backoff_policy");
            int e13 = d90.e(b2, "backoff_delay_duration");
            int e14 = d90.e(b2, "last_enqueue_time");
            int e15 = d90.e(b2, "minimum_retention_duration");
            w52Var = c2;
            try {
                int e16 = d90.e(b2, "schedule_requested_at");
                int e17 = d90.e(b2, "run_in_foreground");
                int e18 = d90.e(b2, "out_of_quota_policy");
                int e19 = d90.e(b2, "period_count");
                int e20 = d90.e(b2, "generation");
                int e21 = d90.e(b2, "next_schedule_time_override");
                int e22 = d90.e(b2, "next_schedule_time_override_generation");
                int e23 = d90.e(b2, "stop_reason");
                int e24 = d90.e(b2, "trace_tag");
                int e25 = d90.e(b2, "required_network_type");
                int e26 = d90.e(b2, "required_network_request");
                int e27 = d90.e(b2, "requires_charging");
                int e28 = d90.e(b2, "requires_device_idle");
                int e29 = d90.e(b2, "requires_battery_not_low");
                int e30 = d90.e(b2, "requires_storage_not_low");
                int e31 = d90.e(b2, "trigger_content_update_delay");
                int e32 = d90.e(b2, "trigger_max_content_delay");
                int e33 = d90.e(b2, "content_uri_triggers");
                int i2 = e15;
                ArrayList arrayList = new ArrayList(b2.getCount());
                while (b2.moveToNext()) {
                    String string = b2.getString(e2);
                    z23.c g2 = m43.g(b2.getInt(e3));
                    String string2 = b2.getString(e4);
                    String string3 = b2.getString(e5);
                    androidx.work.b b3 = androidx.work.b.b(b2.getBlob(e6));
                    androidx.work.b b4 = androidx.work.b.b(b2.getBlob(e7));
                    long j2 = b2.getLong(e8);
                    long j3 = b2.getLong(e9);
                    long j4 = b2.getLong(e10);
                    int i3 = b2.getInt(e11);
                    ob d2 = m43.d(b2.getInt(e12));
                    long j5 = b2.getLong(e13);
                    long j6 = b2.getLong(e14);
                    int i4 = i2;
                    long j7 = b2.getLong(i4);
                    int i5 = e2;
                    int i6 = e16;
                    long j8 = b2.getLong(i6);
                    e16 = i6;
                    int i7 = e17;
                    boolean z = b2.getInt(i7) != 0;
                    e17 = i7;
                    int i8 = e18;
                    js1 f2 = m43.f(b2.getInt(i8));
                    e18 = i8;
                    int i9 = e19;
                    int i10 = b2.getInt(i9);
                    e19 = i9;
                    int i11 = e20;
                    int i12 = b2.getInt(i11);
                    e20 = i11;
                    int i13 = e21;
                    long j9 = b2.getLong(i13);
                    e21 = i13;
                    int i14 = e22;
                    int i15 = b2.getInt(i14);
                    e22 = i14;
                    int i16 = e23;
                    int i17 = b2.getInt(i16);
                    e23 = i16;
                    int i18 = e24;
                    String string4 = b2.isNull(i18) ? null : b2.getString(i18);
                    e24 = i18;
                    int i19 = e25;
                    mn1 e34 = m43.e(b2.getInt(i19));
                    e25 = i19;
                    int i20 = e26;
                    dn1 l2 = m43.l(b2.getBlob(i20));
                    e26 = i20;
                    int i21 = e27;
                    boolean z2 = b2.getInt(i21) != 0;
                    e27 = i21;
                    int i22 = e28;
                    boolean z3 = b2.getInt(i22) != 0;
                    e28 = i22;
                    int i23 = e29;
                    boolean z4 = b2.getInt(i23) != 0;
                    e29 = i23;
                    int i24 = e30;
                    boolean z5 = b2.getInt(i24) != 0;
                    e30 = i24;
                    int i25 = e31;
                    long j10 = b2.getLong(i25);
                    e31 = i25;
                    int i26 = e32;
                    long j11 = b2.getLong(i26);
                    e32 = i26;
                    int i27 = e33;
                    e33 = i27;
                    arrayList.add(new a43(string, g2, string2, string3, b3, b4, j2, j3, j4, new q50(l2, e34, z2, z3, z4, z5, j10, j11, m43.b(b2.getBlob(i27))), i3, d2, j5, j6, j7, j8, z, f2, i10, i12, j9, i15, i17, string4));
                    e2 = i5;
                    i2 = i4;
                }
                b2.close();
                w52Var.g();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                b2.close();
                w52Var.g();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            w52Var = c2;
        }
    }

    @Override // defpackage.b43
    public vn0 p(List list) {
        StringBuilder b2 = vi2.b();
        b2.append("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (");
        int size = list.size();
        vi2.a(b2, size);
        b2.append(")");
        w52 c2 = w52.c(b2.toString(), size);
        Iterator it = list.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            c2.p(i2, (String) it.next());
            i2++;
        }
        return androidx.room.a.a(this.a, true, new String[]{"WorkTag", "WorkProgress", "workspec"}, new j(c2));
    }

    @Override // defpackage.b43
    public z23.c q(String str) {
        w52 c2 = w52.c("SELECT state FROM workspec WHERE id=?", 1);
        c2.p(1, str);
        this.a.d();
        z23.c cVar = null;
        Cursor b2 = r90.b(this.a, c2, false, null);
        try {
            if (b2.moveToFirst()) {
                Integer valueOf = b2.isNull(0) ? null : Integer.valueOf(b2.getInt(0));
                if (valueOf != null) {
                    m43 m43Var = m43.a;
                    cVar = m43.g(valueOf.intValue());
                }
            }
            return cVar;
        } finally {
            b2.close();
            c2.g();
        }
    }

    @Override // defpackage.b43
    public a43 r(String str) {
        w52 w52Var;
        a43 a43Var;
        w52 c2 = w52.c("SELECT * FROM workspec WHERE id=?", 1);
        c2.p(1, str);
        this.a.d();
        Cursor b2 = r90.b(this.a, c2, false, null);
        try {
            int e2 = d90.e(b2, "id");
            int e3 = d90.e(b2, "state");
            int e4 = d90.e(b2, "worker_class_name");
            int e5 = d90.e(b2, "input_merger_class_name");
            int e6 = d90.e(b2, "input");
            int e7 = d90.e(b2, "output");
            int e8 = d90.e(b2, "initial_delay");
            int e9 = d90.e(b2, "interval_duration");
            int e10 = d90.e(b2, "flex_duration");
            int e11 = d90.e(b2, "run_attempt_count");
            int e12 = d90.e(b2, "backoff_policy");
            int e13 = d90.e(b2, "backoff_delay_duration");
            int e14 = d90.e(b2, "last_enqueue_time");
            int e15 = d90.e(b2, "minimum_retention_duration");
            w52Var = c2;
            try {
                int e16 = d90.e(b2, "schedule_requested_at");
                int e17 = d90.e(b2, "run_in_foreground");
                int e18 = d90.e(b2, "out_of_quota_policy");
                int e19 = d90.e(b2, "period_count");
                int e20 = d90.e(b2, "generation");
                int e21 = d90.e(b2, "next_schedule_time_override");
                int e22 = d90.e(b2, "next_schedule_time_override_generation");
                int e23 = d90.e(b2, "stop_reason");
                int e24 = d90.e(b2, "trace_tag");
                int e25 = d90.e(b2, "required_network_type");
                int e26 = d90.e(b2, "required_network_request");
                int e27 = d90.e(b2, "requires_charging");
                int e28 = d90.e(b2, "requires_device_idle");
                int e29 = d90.e(b2, "requires_battery_not_low");
                int e30 = d90.e(b2, "requires_storage_not_low");
                int e31 = d90.e(b2, "trigger_content_update_delay");
                int e32 = d90.e(b2, "trigger_max_content_delay");
                int e33 = d90.e(b2, "content_uri_triggers");
                if (b2.moveToFirst()) {
                    a43Var = new a43(b2.getString(e2), m43.g(b2.getInt(e3)), b2.getString(e4), b2.getString(e5), androidx.work.b.b(b2.getBlob(e6)), androidx.work.b.b(b2.getBlob(e7)), b2.getLong(e8), b2.getLong(e9), b2.getLong(e10), new q50(m43.l(b2.getBlob(e26)), m43.e(b2.getInt(e25)), b2.getInt(e27) != 0, b2.getInt(e28) != 0, b2.getInt(e29) != 0, b2.getInt(e30) != 0, b2.getLong(e31), b2.getLong(e32), m43.b(b2.getBlob(e33))), b2.getInt(e11), m43.d(b2.getInt(e12)), b2.getLong(e13), b2.getLong(e14), b2.getLong(e15), b2.getLong(e16), b2.getInt(e17) != 0, m43.f(b2.getInt(e18)), b2.getInt(e19), b2.getInt(e20), b2.getLong(e21), b2.getInt(e22), b2.getInt(e23), b2.isNull(e24) ? null : b2.getString(e24));
                } else {
                    a43Var = null;
                }
                b2.close();
                w52Var.g();
                return a43Var;
            } catch (Throwable th) {
                th = th;
                b2.close();
                w52Var.g();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            w52Var = c2;
        }
    }

    @Override // defpackage.b43
    public int s(String str) {
        this.a.d();
        lk2 b2 = this.k.b();
        b2.p(1, str);
        try {
            this.a.e();
            try {
                int t = b2.t();
                this.a.D();
                return t;
            } finally {
                this.a.i();
            }
        } finally {
            this.k.h(b2);
        }
    }

    @Override // defpackage.b43
    public void t(a43 a43Var) {
        this.a.d();
        this.a.e();
        try {
            this.b.j(a43Var);
            this.a.D();
        } finally {
            this.a.i();
        }
    }

    @Override // defpackage.b43
    public int u(String str) {
        this.a.d();
        lk2 b2 = this.f.b();
        b2.p(1, str);
        try {
            this.a.e();
            try {
                int t = b2.t();
                this.a.D();
                return t;
            } finally {
                this.a.i();
            }
        } finally {
            this.f.h(b2);
        }
    }

    @Override // defpackage.b43
    public List v(String str) {
        w52 c2 = w52.c("SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        c2.p(1, str);
        this.a.d();
        Cursor b2 = r90.b(this.a, c2, false, null);
        try {
            ArrayList arrayList = new ArrayList(b2.getCount());
            while (b2.moveToNext()) {
                arrayList.add(androidx.work.b.b(b2.getBlob(0)));
            }
            return arrayList;
        } finally {
            b2.close();
            c2.g();
        }
    }

    @Override // defpackage.b43
    public int w(String str) {
        this.a.d();
        lk2 b2 = this.j.b();
        b2.p(1, str);
        try {
            this.a.e();
            try {
                int t = b2.t();
                this.a.D();
                return t;
            } finally {
                this.a.i();
            }
        } finally {
            this.j.h(b2);
        }
    }

    @Override // defpackage.b43
    public int x() {
        w52 c2 = w52.c("Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)", 0);
        this.a.d();
        Cursor b2 = r90.b(this.a, c2, false, null);
        try {
            return b2.moveToFirst() ? b2.getInt(0) : 0;
        } finally {
            b2.close();
            c2.g();
        }
    }

    @Override // defpackage.b43
    public void y(String str, int i2) {
        this.a.d();
        lk2 b2 = this.m.b();
        b2.p(1, str);
        b2.A(2, i2);
        try {
            this.a.e();
            try {
                b2.t();
                this.a.D();
            } finally {
                this.a.i();
            }
        } finally {
            this.m.h(b2);
        }
    }

    @Override // defpackage.b43
    public List z(int i2) {
        w52 w52Var;
        w52 c2 = w52.c("SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?", 1);
        c2.A(1, i2);
        this.a.d();
        Cursor b2 = r90.b(this.a, c2, false, null);
        try {
            int e2 = d90.e(b2, "id");
            int e3 = d90.e(b2, "state");
            int e4 = d90.e(b2, "worker_class_name");
            int e5 = d90.e(b2, "input_merger_class_name");
            int e6 = d90.e(b2, "input");
            int e7 = d90.e(b2, "output");
            int e8 = d90.e(b2, "initial_delay");
            int e9 = d90.e(b2, "interval_duration");
            int e10 = d90.e(b2, "flex_duration");
            int e11 = d90.e(b2, "run_attempt_count");
            int e12 = d90.e(b2, "backoff_policy");
            int e13 = d90.e(b2, "backoff_delay_duration");
            int e14 = d90.e(b2, "last_enqueue_time");
            int e15 = d90.e(b2, "minimum_retention_duration");
            w52Var = c2;
            try {
                int e16 = d90.e(b2, "schedule_requested_at");
                int e17 = d90.e(b2, "run_in_foreground");
                int e18 = d90.e(b2, "out_of_quota_policy");
                int e19 = d90.e(b2, "period_count");
                int e20 = d90.e(b2, "generation");
                int e21 = d90.e(b2, "next_schedule_time_override");
                int e22 = d90.e(b2, "next_schedule_time_override_generation");
                int e23 = d90.e(b2, "stop_reason");
                int e24 = d90.e(b2, "trace_tag");
                int e25 = d90.e(b2, "required_network_type");
                int e26 = d90.e(b2, "required_network_request");
                int e27 = d90.e(b2, "requires_charging");
                int e28 = d90.e(b2, "requires_device_idle");
                int e29 = d90.e(b2, "requires_battery_not_low");
                int e30 = d90.e(b2, "requires_storage_not_low");
                int e31 = d90.e(b2, "trigger_content_update_delay");
                int e32 = d90.e(b2, "trigger_max_content_delay");
                int e33 = d90.e(b2, "content_uri_triggers");
                int i3 = e15;
                ArrayList arrayList = new ArrayList(b2.getCount());
                while (b2.moveToNext()) {
                    String string = b2.getString(e2);
                    z23.c g2 = m43.g(b2.getInt(e3));
                    String string2 = b2.getString(e4);
                    String string3 = b2.getString(e5);
                    androidx.work.b b3 = androidx.work.b.b(b2.getBlob(e6));
                    androidx.work.b b4 = androidx.work.b.b(b2.getBlob(e7));
                    long j2 = b2.getLong(e8);
                    long j3 = b2.getLong(e9);
                    long j4 = b2.getLong(e10);
                    int i4 = b2.getInt(e11);
                    ob d2 = m43.d(b2.getInt(e12));
                    long j5 = b2.getLong(e13);
                    long j6 = b2.getLong(e14);
                    int i5 = i3;
                    long j7 = b2.getLong(i5);
                    int i6 = e2;
                    int i7 = e16;
                    long j8 = b2.getLong(i7);
                    e16 = i7;
                    int i8 = e17;
                    boolean z = b2.getInt(i8) != 0;
                    e17 = i8;
                    int i9 = e18;
                    js1 f2 = m43.f(b2.getInt(i9));
                    e18 = i9;
                    int i10 = e19;
                    int i11 = b2.getInt(i10);
                    e19 = i10;
                    int i12 = e20;
                    int i13 = b2.getInt(i12);
                    e20 = i12;
                    int i14 = e21;
                    long j9 = b2.getLong(i14);
                    e21 = i14;
                    int i15 = e22;
                    int i16 = b2.getInt(i15);
                    e22 = i15;
                    int i17 = e23;
                    int i18 = b2.getInt(i17);
                    e23 = i17;
                    int i19 = e24;
                    String string4 = b2.isNull(i19) ? null : b2.getString(i19);
                    e24 = i19;
                    int i20 = e25;
                    mn1 e34 = m43.e(b2.getInt(i20));
                    e25 = i20;
                    int i21 = e26;
                    dn1 l2 = m43.l(b2.getBlob(i21));
                    e26 = i21;
                    int i22 = e27;
                    boolean z2 = b2.getInt(i22) != 0;
                    e27 = i22;
                    int i23 = e28;
                    boolean z3 = b2.getInt(i23) != 0;
                    e28 = i23;
                    int i24 = e29;
                    boolean z4 = b2.getInt(i24) != 0;
                    e29 = i24;
                    int i25 = e30;
                    boolean z5 = b2.getInt(i25) != 0;
                    e30 = i25;
                    int i26 = e31;
                    long j10 = b2.getLong(i26);
                    e31 = i26;
                    int i27 = e32;
                    long j11 = b2.getLong(i27);
                    e32 = i27;
                    int i28 = e33;
                    e33 = i28;
                    arrayList.add(new a43(string, g2, string2, string3, b3, b4, j2, j3, j4, new q50(l2, e34, z2, z3, z4, z5, j10, j11, m43.b(b2.getBlob(i28))), i4, d2, j5, j6, j7, j8, z, f2, i11, i13, j9, i16, i18, string4));
                    e2 = i6;
                    i3 = i5;
                }
                b2.close();
                w52Var.g();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                b2.close();
                w52Var.g();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            w52Var = c2;
        }
    }
}
