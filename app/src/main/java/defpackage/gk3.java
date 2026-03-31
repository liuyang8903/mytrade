package defpackage;

import androidx.work.b;
import defpackage.aj3;
import defpackage.vh3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class gk3 implements bj3 {
    public static final c d = new c(null);
    private final sf2 a;
    private final fl0 b;
    private final el0 c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends fl0 {
        a() {
        }

        @Override // defpackage.fl0
        protected String b() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`trace_tag`,`backoff_on_system_interruptions`,`required_network_type`,`required_network_request`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.fl0
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(ci2 ci2Var, aj3 aj3Var) {
            k61.e(ci2Var, "statement");
            k61.e(aj3Var, "entity");
            ci2Var.I(1, aj3Var.a);
            ci2Var.a(2, ok3.k(aj3Var.b));
            ci2Var.I(3, aj3Var.c);
            ci2Var.I(4, aj3Var.d);
            b.C0054b c0054b = androidx.work.b.b;
            ci2Var.d(5, c0054b.e(aj3Var.e));
            ci2Var.d(6, c0054b.e(aj3Var.f));
            ci2Var.a(7, aj3Var.g);
            ci2Var.a(8, aj3Var.h);
            ci2Var.a(9, aj3Var.i);
            ci2Var.a(10, aj3Var.k);
            ci2Var.a(11, ok3.a(aj3Var.l));
            ci2Var.a(12, aj3Var.m);
            ci2Var.a(13, aj3Var.n);
            ci2Var.a(14, aj3Var.o);
            ci2Var.a(15, aj3Var.p);
            ci2Var.a(16, aj3Var.q ? 1L : 0L);
            ci2Var.a(17, ok3.i(aj3Var.r));
            ci2Var.a(18, aj3Var.j());
            ci2Var.a(19, aj3Var.g());
            ci2Var.a(20, aj3Var.h());
            ci2Var.a(21, aj3Var.i());
            ci2Var.a(22, aj3Var.k());
            String l = aj3Var.l();
            if (l == null) {
                ci2Var.f(23);
            } else {
                ci2Var.I(23, l);
            }
            Boolean f = aj3Var.f();
            if ((f != null ? Integer.valueOf(f.booleanValue() ? 1 : 0) : null) == null) {
                ci2Var.f(24);
            } else {
                ci2Var.a(24, r0.intValue());
            }
            x60 x60Var = aj3Var.j;
            ci2Var.a(25, ok3.h(x60Var.f()));
            ci2Var.d(26, ok3.c(x60Var.e()));
            ci2Var.a(27, x60Var.i() ? 1L : 0L);
            ci2Var.a(28, x60Var.j() ? 1L : 0L);
            ci2Var.a(29, x60Var.h() ? 1L : 0L);
            ci2Var.a(30, x60Var.k() ? 1L : 0L);
            ci2Var.a(31, x60Var.b());
            ci2Var.a(32, x60Var.a());
            ci2Var.d(33, ok3.j(x60Var.c()));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b extends el0 {
        b() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c {
        public /* synthetic */ c(qc0 qc0Var) {
            this();
        }

        public final List a() {
            return j20.j();
        }

        private c() {
        }
    }

    public gk3(sf2 sf2Var) {
        k61.e(sf2Var, "__db");
        this.a = sf2Var;
        this.b = new a();
        this.c = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int A0(String str, long j, String str2, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            l0.a(1, j);
            l0.I(2, str2);
            l0.k0();
            return wg2.a(vg2Var);
        } finally {
            l0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int B0(String str, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            l0.k0();
            return wg2.a(vg2Var);
        } finally {
            l0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 C0(String str, String str2, int i, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            l0.I(1, str2);
            l0.a(2, i);
            l0.k0();
            l0.close();
            return b83.a;
        } catch (Throwable th) {
            l0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int D0(String str, String str2, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            l0.I(1, str2);
            l0.k0();
            return wg2.a(vg2Var);
        } finally {
            l0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int E0(String str, String str2, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            l0.I(1, str2);
            l0.k0();
            return wg2.a(vg2Var);
        } finally {
            l0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 F0(String str, long j, String str2, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            l0.a(1, j);
            l0.I(2, str2);
            l0.k0();
            l0.close();
            return b83.a;
        } catch (Throwable th) {
            l0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 G0(String str, androidx.work.b bVar, String str2, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            l0.d(1, androidx.work.b.b.e(bVar));
            l0.I(2, str2);
            l0.k0();
            l0.close();
            return b83.a;
        } catch (Throwable th) {
            l0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int H0(String str, vh3.c cVar, String str2, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            l0.a(1, ok3.k(cVar));
            l0.I(2, str2);
            l0.k0();
            return wg2.a(vg2Var);
        } finally {
            l0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 I0(String str, int i, String str2, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            l0.a(1, i);
            l0.I(2, str2);
            l0.k0();
            l0.close();
            return b83.a;
        } catch (Throwable th) {
            l0.close();
            throw th;
        }
    }

    private final void e0(final vg2 vg2Var, z7 z7Var) {
        Set keySet = z7Var.keySet();
        if (keySet.isEmpty()) {
            return;
        }
        if (z7Var.size() > 999) {
            qd2.a(z7Var, true, new nv0() { // from class: nj3
                @Override // defpackage.nv0
                public final Object invoke(Object obj) {
                    b83 f0;
                    f0 = gk3.f0(gk3.this, vg2Var, (z7) obj);
                    return f0;
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        su2.a(sb, keySet.size());
        sb.append(")");
        String sb2 = sb.toString();
        k61.d(sb2, "toString(...)");
        ci2 l0 = vg2Var.l0(sb2);
        Iterator it = keySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            l0.I(i, (String) it.next());
            i++;
        }
        try {
            int c2 = di2.c(l0, "work_spec_id");
            if (c2 == -1) {
                return;
            }
            while (l0.k0()) {
                List list = (List) z7Var.get(l0.Q(c2));
                if (list != null) {
                    list.add(androidx.work.b.b.a(l0.getBlob(0)));
                }
            }
        } finally {
            l0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 f0(gk3 gk3Var, vg2 vg2Var, z7 z7Var) {
        k61.e(z7Var, "_tmpMap");
        gk3Var.e0(vg2Var, z7Var);
        return b83.a;
    }

    private final void g0(final vg2 vg2Var, z7 z7Var) {
        Set keySet = z7Var.keySet();
        if (keySet.isEmpty()) {
            return;
        }
        if (z7Var.size() > 999) {
            qd2.a(z7Var, true, new nv0() { // from class: pj3
                @Override // defpackage.nv0
                public final Object invoke(Object obj) {
                    b83 h0;
                    h0 = gk3.h0(gk3.this, vg2Var, (z7) obj);
                    return h0;
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        su2.a(sb, keySet.size());
        sb.append(")");
        String sb2 = sb.toString();
        k61.d(sb2, "toString(...)");
        ci2 l0 = vg2Var.l0(sb2);
        Iterator it = keySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            l0.I(i, (String) it.next());
            i++;
        }
        try {
            int c2 = di2.c(l0, "work_spec_id");
            if (c2 == -1) {
                return;
            }
            while (l0.k0()) {
                List list = (List) z7Var.get(l0.Q(c2));
                if (list != null) {
                    list.add(l0.Q(0));
                }
            }
        } finally {
            l0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 h0(gk3 gk3Var, vg2 vg2Var, z7 z7Var) {
        k61.e(z7Var, "_tmpMap");
        gk3Var.g0(vg2Var, z7Var);
        return b83.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int i0(String str, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            return l0.k0() ? (int) l0.getLong(0) : 0;
        } finally {
            l0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 j0(String str, String str2, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            l0.I(1, str2);
            l0.k0();
            l0.close();
            return b83.a;
        } catch (Throwable th) {
            l0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List k0(String str, int i, vg2 vg2Var) {
        int i2;
        Integer valueOf;
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            l0.a(1, i);
            int d2 = di2.d(l0, "id");
            int d3 = di2.d(l0, "state");
            int d4 = di2.d(l0, "worker_class_name");
            int d5 = di2.d(l0, "input_merger_class_name");
            int d6 = di2.d(l0, "input");
            int d7 = di2.d(l0, "output");
            int d8 = di2.d(l0, "initial_delay");
            int d9 = di2.d(l0, "interval_duration");
            int d10 = di2.d(l0, "flex_duration");
            int d11 = di2.d(l0, "run_attempt_count");
            int d12 = di2.d(l0, "backoff_policy");
            int d13 = di2.d(l0, "backoff_delay_duration");
            int d14 = di2.d(l0, "last_enqueue_time");
            int d15 = di2.d(l0, "minimum_retention_duration");
            int d16 = di2.d(l0, "schedule_requested_at");
            int d17 = di2.d(l0, "run_in_foreground");
            int d18 = di2.d(l0, "out_of_quota_policy");
            int d19 = di2.d(l0, "period_count");
            int d20 = di2.d(l0, "generation");
            int d21 = di2.d(l0, "next_schedule_time_override");
            int d22 = di2.d(l0, "next_schedule_time_override_generation");
            int d23 = di2.d(l0, "stop_reason");
            int d24 = di2.d(l0, "trace_tag");
            int d25 = di2.d(l0, "backoff_on_system_interruptions");
            int d26 = di2.d(l0, "required_network_type");
            int d27 = di2.d(l0, "required_network_request");
            int d28 = di2.d(l0, "requires_charging");
            int d29 = di2.d(l0, "requires_device_idle");
            int d30 = di2.d(l0, "requires_battery_not_low");
            int d31 = di2.d(l0, "requires_storage_not_low");
            int d32 = di2.d(l0, "trigger_content_update_delay");
            int d33 = di2.d(l0, "trigger_max_content_delay");
            int d34 = di2.d(l0, "content_uri_triggers");
            ArrayList arrayList = new ArrayList();
            while (l0.k0()) {
                String Q = l0.Q(d2);
                int i3 = d14;
                int i4 = d15;
                vh3.c g = ok3.g((int) l0.getLong(d3));
                String Q2 = l0.Q(d4);
                String Q3 = l0.Q(d5);
                byte[] blob = l0.getBlob(d6);
                b.C0054b c0054b = androidx.work.b.b;
                androidx.work.b a2 = c0054b.a(blob);
                androidx.work.b a3 = c0054b.a(l0.getBlob(d7));
                long j = l0.getLong(d8);
                long j2 = l0.getLong(d9);
                long j3 = l0.getLong(d10);
                int i5 = (int) l0.getLong(d11);
                int i6 = d2;
                int i7 = d3;
                sb d35 = ok3.d((int) l0.getLong(d12));
                long j4 = l0.getLong(d13);
                long j5 = l0.getLong(i3);
                long j6 = l0.getLong(i4);
                int i8 = d16;
                long j7 = l0.getLong(i8);
                d16 = i8;
                int i9 = d17;
                int i10 = d4;
                boolean z = ((int) l0.getLong(i9)) != 0;
                int i11 = d18;
                int i12 = d5;
                j02 f = ok3.f((int) l0.getLong(i11));
                int i13 = d19;
                int i14 = (int) l0.getLong(i13);
                int i15 = d20;
                int i16 = (int) l0.getLong(i15);
                int i17 = d21;
                long j8 = l0.getLong(i17);
                int i18 = d22;
                int i19 = (int) l0.getLong(i18);
                d22 = i18;
                int i20 = d23;
                int i21 = (int) l0.getLong(i20);
                int i22 = d24;
                Boolean bool = null;
                String Q4 = l0.isNull(i22) ? null : l0.Q(i22);
                int i23 = d25;
                if (l0.isNull(i23)) {
                    i2 = i22;
                    d23 = i20;
                    valueOf = null;
                } else {
                    i2 = i22;
                    d23 = i20;
                    valueOf = Integer.valueOf((int) l0.getLong(i23));
                }
                if (valueOf != null) {
                    bool = Boolean.valueOf(valueOf.intValue() != 0);
                }
                Boolean bool2 = bool;
                int i24 = d26;
                yt1 e = ok3.e((int) l0.getLong(i24));
                int i25 = d27;
                nt1 l = ok3.l(l0.getBlob(i25));
                int i26 = d28;
                boolean z2 = ((int) l0.getLong(i26)) != 0;
                int i27 = d29;
                boolean z3 = ((int) l0.getLong(i27)) != 0;
                int i28 = d30;
                boolean z4 = ((int) l0.getLong(i28)) != 0;
                d30 = i28;
                int i29 = d31;
                int i30 = d32;
                int i31 = d33;
                d32 = i30;
                int i32 = d34;
                arrayList.add(new aj3(Q, g, Q2, Q3, a2, a3, j, j2, j3, new x60(l, e, z2, z3, z4, ((int) l0.getLong(i29)) != 0, l0.getLong(i30), l0.getLong(i31), ok3.b(l0.getBlob(i32))), i5, d35, j4, j5, j6, j7, z, f, i14, i16, j8, i19, i21, Q4, bool2));
                d29 = i27;
                d5 = i12;
                d18 = i11;
                d19 = i13;
                d20 = i15;
                d21 = i17;
                d24 = i2;
                d25 = i23;
                d26 = i24;
                d27 = i25;
                d28 = i26;
                d34 = i32;
                d33 = i31;
                d31 = i29;
                d2 = i6;
                d14 = i3;
                d15 = i4;
                d3 = i7;
                d4 = i10;
                d17 = i9;
            }
            l0.close();
            return arrayList;
        } catch (Throwable th) {
            l0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List l0(String str, int i, vg2 vg2Var) {
        int i2;
        Integer valueOf;
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            l0.a(1, i);
            int d2 = di2.d(l0, "id");
            int d3 = di2.d(l0, "state");
            int d4 = di2.d(l0, "worker_class_name");
            int d5 = di2.d(l0, "input_merger_class_name");
            int d6 = di2.d(l0, "input");
            int d7 = di2.d(l0, "output");
            int d8 = di2.d(l0, "initial_delay");
            int d9 = di2.d(l0, "interval_duration");
            int d10 = di2.d(l0, "flex_duration");
            int d11 = di2.d(l0, "run_attempt_count");
            int d12 = di2.d(l0, "backoff_policy");
            int d13 = di2.d(l0, "backoff_delay_duration");
            int d14 = di2.d(l0, "last_enqueue_time");
            int d15 = di2.d(l0, "minimum_retention_duration");
            int d16 = di2.d(l0, "schedule_requested_at");
            int d17 = di2.d(l0, "run_in_foreground");
            int d18 = di2.d(l0, "out_of_quota_policy");
            int d19 = di2.d(l0, "period_count");
            int d20 = di2.d(l0, "generation");
            int d21 = di2.d(l0, "next_schedule_time_override");
            int d22 = di2.d(l0, "next_schedule_time_override_generation");
            int d23 = di2.d(l0, "stop_reason");
            int d24 = di2.d(l0, "trace_tag");
            int d25 = di2.d(l0, "backoff_on_system_interruptions");
            int d26 = di2.d(l0, "required_network_type");
            int d27 = di2.d(l0, "required_network_request");
            int d28 = di2.d(l0, "requires_charging");
            int d29 = di2.d(l0, "requires_device_idle");
            int d30 = di2.d(l0, "requires_battery_not_low");
            int d31 = di2.d(l0, "requires_storage_not_low");
            int d32 = di2.d(l0, "trigger_content_update_delay");
            int d33 = di2.d(l0, "trigger_max_content_delay");
            int d34 = di2.d(l0, "content_uri_triggers");
            ArrayList arrayList = new ArrayList();
            while (l0.k0()) {
                String Q = l0.Q(d2);
                int i3 = d14;
                int i4 = d15;
                vh3.c g = ok3.g((int) l0.getLong(d3));
                String Q2 = l0.Q(d4);
                String Q3 = l0.Q(d5);
                byte[] blob = l0.getBlob(d6);
                b.C0054b c0054b = androidx.work.b.b;
                androidx.work.b a2 = c0054b.a(blob);
                androidx.work.b a3 = c0054b.a(l0.getBlob(d7));
                long j = l0.getLong(d8);
                long j2 = l0.getLong(d9);
                long j3 = l0.getLong(d10);
                int i5 = (int) l0.getLong(d11);
                int i6 = d2;
                int i7 = d3;
                sb d35 = ok3.d((int) l0.getLong(d12));
                long j4 = l0.getLong(d13);
                long j5 = l0.getLong(i3);
                long j6 = l0.getLong(i4);
                int i8 = d16;
                long j7 = l0.getLong(i8);
                d16 = i8;
                int i9 = d17;
                int i10 = d4;
                boolean z = ((int) l0.getLong(i9)) != 0;
                int i11 = d18;
                int i12 = d5;
                j02 f = ok3.f((int) l0.getLong(i11));
                int i13 = d19;
                int i14 = (int) l0.getLong(i13);
                int i15 = d20;
                int i16 = (int) l0.getLong(i15);
                int i17 = d21;
                long j8 = l0.getLong(i17);
                int i18 = d22;
                int i19 = (int) l0.getLong(i18);
                d22 = i18;
                int i20 = d23;
                int i21 = (int) l0.getLong(i20);
                int i22 = d24;
                Boolean bool = null;
                String Q4 = l0.isNull(i22) ? null : l0.Q(i22);
                int i23 = d25;
                if (l0.isNull(i23)) {
                    i2 = i22;
                    d23 = i20;
                    valueOf = null;
                } else {
                    i2 = i22;
                    d23 = i20;
                    valueOf = Integer.valueOf((int) l0.getLong(i23));
                }
                if (valueOf != null) {
                    bool = Boolean.valueOf(valueOf.intValue() != 0);
                }
                Boolean bool2 = bool;
                int i24 = d26;
                yt1 e = ok3.e((int) l0.getLong(i24));
                int i25 = d27;
                nt1 l = ok3.l(l0.getBlob(i25));
                int i26 = d28;
                boolean z2 = ((int) l0.getLong(i26)) != 0;
                int i27 = d29;
                boolean z3 = ((int) l0.getLong(i27)) != 0;
                int i28 = d30;
                boolean z4 = ((int) l0.getLong(i28)) != 0;
                d30 = i28;
                int i29 = d31;
                int i30 = d32;
                int i31 = d33;
                d32 = i30;
                int i32 = d34;
                arrayList.add(new aj3(Q, g, Q2, Q3, a2, a3, j, j2, j3, new x60(l, e, z2, z3, z4, ((int) l0.getLong(i29)) != 0, l0.getLong(i30), l0.getLong(i31), ok3.b(l0.getBlob(i32))), i5, d35, j4, j5, j6, j7, z, f, i14, i16, j8, i19, i21, Q4, bool2));
                d29 = i27;
                d5 = i12;
                d18 = i11;
                d19 = i13;
                d20 = i15;
                d21 = i17;
                d24 = i2;
                d25 = i23;
                d26 = i24;
                d27 = i25;
                d28 = i26;
                d34 = i32;
                d33 = i31;
                d31 = i29;
                d2 = i6;
                d14 = i3;
                d15 = i4;
                d3 = i7;
                d4 = i10;
                d17 = i9;
            }
            l0.close();
            return arrayList;
        } catch (Throwable th) {
            l0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List m0(String str, vg2 vg2Var) {
        int i;
        int i2;
        Integer valueOf;
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            int d2 = di2.d(l0, "id");
            int d3 = di2.d(l0, "state");
            int d4 = di2.d(l0, "worker_class_name");
            int d5 = di2.d(l0, "input_merger_class_name");
            int d6 = di2.d(l0, "input");
            int d7 = di2.d(l0, "output");
            int d8 = di2.d(l0, "initial_delay");
            int d9 = di2.d(l0, "interval_duration");
            int d10 = di2.d(l0, "flex_duration");
            int d11 = di2.d(l0, "run_attempt_count");
            int d12 = di2.d(l0, "backoff_policy");
            int d13 = di2.d(l0, "backoff_delay_duration");
            int d14 = di2.d(l0, "last_enqueue_time");
            int d15 = di2.d(l0, "minimum_retention_duration");
            int d16 = di2.d(l0, "schedule_requested_at");
            int d17 = di2.d(l0, "run_in_foreground");
            int d18 = di2.d(l0, "out_of_quota_policy");
            int d19 = di2.d(l0, "period_count");
            int d20 = di2.d(l0, "generation");
            int d21 = di2.d(l0, "next_schedule_time_override");
            int d22 = di2.d(l0, "next_schedule_time_override_generation");
            int d23 = di2.d(l0, "stop_reason");
            int d24 = di2.d(l0, "trace_tag");
            int d25 = di2.d(l0, "backoff_on_system_interruptions");
            int d26 = di2.d(l0, "required_network_type");
            int d27 = di2.d(l0, "required_network_request");
            int d28 = di2.d(l0, "requires_charging");
            int d29 = di2.d(l0, "requires_device_idle");
            int d30 = di2.d(l0, "requires_battery_not_low");
            int d31 = di2.d(l0, "requires_storage_not_low");
            int d32 = di2.d(l0, "trigger_content_update_delay");
            int d33 = di2.d(l0, "trigger_max_content_delay");
            int d34 = di2.d(l0, "content_uri_triggers");
            ArrayList arrayList = new ArrayList();
            while (l0.k0()) {
                String Q = l0.Q(d2);
                int i3 = d15;
                ArrayList arrayList2 = arrayList;
                vh3.c g = ok3.g((int) l0.getLong(d3));
                String Q2 = l0.Q(d4);
                String Q3 = l0.Q(d5);
                byte[] blob = l0.getBlob(d6);
                b.C0054b c0054b = androidx.work.b.b;
                androidx.work.b a2 = c0054b.a(blob);
                androidx.work.b a3 = c0054b.a(l0.getBlob(d7));
                long j = l0.getLong(d8);
                long j2 = l0.getLong(d9);
                long j3 = l0.getLong(d10);
                int i4 = (int) l0.getLong(d11);
                int i5 = d3;
                int i6 = d4;
                sb d35 = ok3.d((int) l0.getLong(d12));
                long j4 = l0.getLong(d13);
                long j5 = l0.getLong(d14);
                long j6 = l0.getLong(i3);
                int i7 = d16;
                long j7 = l0.getLong(i7);
                int i8 = d2;
                int i9 = d17;
                boolean z = ((int) l0.getLong(i9)) != 0;
                int i10 = d18;
                int i11 = d5;
                j02 f = ok3.f((int) l0.getLong(i10));
                int i12 = d19;
                int i13 = d6;
                int i14 = (int) l0.getLong(i12);
                int i15 = d20;
                int i16 = (int) l0.getLong(i15);
                int i17 = d21;
                long j8 = l0.getLong(i17);
                int i18 = d22;
                int i19 = (int) l0.getLong(i18);
                int i20 = d23;
                int i21 = (int) l0.getLong(i20);
                int i22 = d24;
                Boolean bool = null;
                String Q4 = l0.isNull(i22) ? null : l0.Q(i22);
                int i23 = d25;
                if (l0.isNull(i23)) {
                    i = i19;
                    i2 = i20;
                    valueOf = null;
                } else {
                    i = i19;
                    i2 = i20;
                    valueOf = Integer.valueOf((int) l0.getLong(i23));
                }
                if (valueOf != null) {
                    bool = Boolean.valueOf(valueOf.intValue() != 0);
                }
                int i24 = d26;
                Boolean bool2 = bool;
                yt1 e = ok3.e((int) l0.getLong(i24));
                int i25 = d27;
                nt1 l = ok3.l(l0.getBlob(i25));
                d26 = i24;
                d27 = i25;
                int i26 = d28;
                boolean z2 = ((int) l0.getLong(i26)) != 0;
                d28 = i26;
                int i27 = d29;
                boolean z3 = ((int) l0.getLong(i27)) != 0;
                int i28 = d30;
                boolean z4 = ((int) l0.getLong(i28)) != 0;
                d30 = i28;
                int i29 = d31;
                int i30 = d32;
                int i31 = d33;
                int i32 = d34;
                d34 = i32;
                arrayList2.add(new aj3(Q, g, Q2, Q3, a2, a3, j, j2, j3, new x60(l, e, z2, z3, z4, ((int) l0.getLong(i29)) != 0, l0.getLong(i30), l0.getLong(i31), ok3.b(l0.getBlob(i32))), i4, d35, j4, j5, j6, j7, z, f, i14, i16, j8, i, i21, Q4, bool2));
                d31 = i29;
                d5 = i11;
                d18 = i10;
                d20 = i15;
                d23 = i2;
                d25 = i23;
                d32 = i30;
                d33 = i31;
                d3 = i5;
                d15 = i3;
                d4 = i6;
                arrayList = arrayList2;
                d2 = i8;
                d16 = i7;
                d17 = i9;
                d21 = i17;
                d22 = i18;
                d24 = i22;
                d29 = i27;
                d6 = i13;
                d19 = i12;
            }
            ArrayList arrayList3 = arrayList;
            l0.close();
            return arrayList3;
        } catch (Throwable th) {
            l0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List n0(String str, String str2, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            l0.I(1, str2);
            ArrayList arrayList = new ArrayList();
            while (l0.k0()) {
                arrayList.add(androidx.work.b.b.a(l0.getBlob(0)));
            }
            return arrayList;
        } finally {
            l0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List o0(String str, long j, vg2 vg2Var) {
        int i;
        Integer valueOf;
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            l0.a(1, j);
            int d2 = di2.d(l0, "id");
            int d3 = di2.d(l0, "state");
            int d4 = di2.d(l0, "worker_class_name");
            int d5 = di2.d(l0, "input_merger_class_name");
            int d6 = di2.d(l0, "input");
            int d7 = di2.d(l0, "output");
            int d8 = di2.d(l0, "initial_delay");
            int d9 = di2.d(l0, "interval_duration");
            int d10 = di2.d(l0, "flex_duration");
            int d11 = di2.d(l0, "run_attempt_count");
            int d12 = di2.d(l0, "backoff_policy");
            int d13 = di2.d(l0, "backoff_delay_duration");
            int d14 = di2.d(l0, "last_enqueue_time");
            int d15 = di2.d(l0, "minimum_retention_duration");
            int d16 = di2.d(l0, "schedule_requested_at");
            int d17 = di2.d(l0, "run_in_foreground");
            int d18 = di2.d(l0, "out_of_quota_policy");
            int d19 = di2.d(l0, "period_count");
            int d20 = di2.d(l0, "generation");
            int d21 = di2.d(l0, "next_schedule_time_override");
            int d22 = di2.d(l0, "next_schedule_time_override_generation");
            int d23 = di2.d(l0, "stop_reason");
            int d24 = di2.d(l0, "trace_tag");
            int d25 = di2.d(l0, "backoff_on_system_interruptions");
            int d26 = di2.d(l0, "required_network_type");
            int d27 = di2.d(l0, "required_network_request");
            int d28 = di2.d(l0, "requires_charging");
            int d29 = di2.d(l0, "requires_device_idle");
            int d30 = di2.d(l0, "requires_battery_not_low");
            int d31 = di2.d(l0, "requires_storage_not_low");
            int d32 = di2.d(l0, "trigger_content_update_delay");
            int d33 = di2.d(l0, "trigger_max_content_delay");
            int d34 = di2.d(l0, "content_uri_triggers");
            ArrayList arrayList = new ArrayList();
            while (l0.k0()) {
                String Q = l0.Q(d2);
                int i2 = d14;
                int i3 = d15;
                vh3.c g = ok3.g((int) l0.getLong(d3));
                String Q2 = l0.Q(d4);
                String Q3 = l0.Q(d5);
                byte[] blob = l0.getBlob(d6);
                b.C0054b c0054b = androidx.work.b.b;
                androidx.work.b a2 = c0054b.a(blob);
                androidx.work.b a3 = c0054b.a(l0.getBlob(d7));
                long j2 = l0.getLong(d8);
                long j3 = l0.getLong(d9);
                long j4 = l0.getLong(d10);
                int i4 = (int) l0.getLong(d11);
                int i5 = d2;
                int i6 = d3;
                sb d35 = ok3.d((int) l0.getLong(d12));
                long j5 = l0.getLong(d13);
                long j6 = l0.getLong(i2);
                long j7 = l0.getLong(i3);
                int i7 = d16;
                long j8 = l0.getLong(i7);
                d16 = i7;
                int i8 = d17;
                int i9 = d4;
                boolean z = ((int) l0.getLong(i8)) != 0;
                int i10 = d18;
                int i11 = d5;
                j02 f = ok3.f((int) l0.getLong(i10));
                int i12 = d19;
                int i13 = (int) l0.getLong(i12);
                int i14 = d20;
                int i15 = (int) l0.getLong(i14);
                int i16 = d21;
                long j9 = l0.getLong(i16);
                int i17 = d22;
                int i18 = (int) l0.getLong(i17);
                d22 = i17;
                int i19 = d23;
                int i20 = (int) l0.getLong(i19);
                int i21 = d24;
                Boolean bool = null;
                String Q4 = l0.isNull(i21) ? null : l0.Q(i21);
                int i22 = d25;
                if (l0.isNull(i22)) {
                    i = i21;
                    d23 = i19;
                    valueOf = null;
                } else {
                    i = i21;
                    d23 = i19;
                    valueOf = Integer.valueOf((int) l0.getLong(i22));
                }
                if (valueOf != null) {
                    bool = Boolean.valueOf(valueOf.intValue() != 0);
                }
                Boolean bool2 = bool;
                int i23 = d26;
                yt1 e = ok3.e((int) l0.getLong(i23));
                int i24 = d27;
                nt1 l = ok3.l(l0.getBlob(i24));
                int i25 = d28;
                boolean z2 = ((int) l0.getLong(i25)) != 0;
                int i26 = d29;
                boolean z3 = ((int) l0.getLong(i26)) != 0;
                int i27 = d30;
                boolean z4 = ((int) l0.getLong(i27)) != 0;
                d30 = i27;
                int i28 = d31;
                int i29 = d32;
                int i30 = d33;
                d32 = i29;
                int i31 = d34;
                arrayList.add(new aj3(Q, g, Q2, Q3, a2, a3, j2, j3, j4, new x60(l, e, z2, z3, z4, ((int) l0.getLong(i28)) != 0, l0.getLong(i29), l0.getLong(i30), ok3.b(l0.getBlob(i31))), i4, d35, j5, j6, j7, j8, z, f, i13, i15, j9, i18, i20, Q4, bool2));
                d5 = i11;
                d18 = i10;
                d19 = i12;
                d20 = i14;
                d21 = i16;
                d24 = i;
                d25 = i22;
                d26 = i23;
                d27 = i24;
                d28 = i25;
                d29 = i26;
                d34 = i31;
                d33 = i30;
                d31 = i28;
                d2 = i5;
                d14 = i2;
                d15 = i3;
                d3 = i6;
                d4 = i9;
                d17 = i8;
            }
            l0.close();
            return arrayList;
        } catch (Throwable th) {
            l0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List p0(String str, vg2 vg2Var) {
        int i;
        int i2;
        Integer valueOf;
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            int d2 = di2.d(l0, "id");
            int d3 = di2.d(l0, "state");
            int d4 = di2.d(l0, "worker_class_name");
            int d5 = di2.d(l0, "input_merger_class_name");
            int d6 = di2.d(l0, "input");
            int d7 = di2.d(l0, "output");
            int d8 = di2.d(l0, "initial_delay");
            int d9 = di2.d(l0, "interval_duration");
            int d10 = di2.d(l0, "flex_duration");
            int d11 = di2.d(l0, "run_attempt_count");
            int d12 = di2.d(l0, "backoff_policy");
            int d13 = di2.d(l0, "backoff_delay_duration");
            int d14 = di2.d(l0, "last_enqueue_time");
            int d15 = di2.d(l0, "minimum_retention_duration");
            int d16 = di2.d(l0, "schedule_requested_at");
            int d17 = di2.d(l0, "run_in_foreground");
            int d18 = di2.d(l0, "out_of_quota_policy");
            int d19 = di2.d(l0, "period_count");
            int d20 = di2.d(l0, "generation");
            int d21 = di2.d(l0, "next_schedule_time_override");
            int d22 = di2.d(l0, "next_schedule_time_override_generation");
            int d23 = di2.d(l0, "stop_reason");
            int d24 = di2.d(l0, "trace_tag");
            int d25 = di2.d(l0, "backoff_on_system_interruptions");
            int d26 = di2.d(l0, "required_network_type");
            int d27 = di2.d(l0, "required_network_request");
            int d28 = di2.d(l0, "requires_charging");
            int d29 = di2.d(l0, "requires_device_idle");
            int d30 = di2.d(l0, "requires_battery_not_low");
            int d31 = di2.d(l0, "requires_storage_not_low");
            int d32 = di2.d(l0, "trigger_content_update_delay");
            int d33 = di2.d(l0, "trigger_max_content_delay");
            int d34 = di2.d(l0, "content_uri_triggers");
            ArrayList arrayList = new ArrayList();
            while (l0.k0()) {
                String Q = l0.Q(d2);
                int i3 = d15;
                ArrayList arrayList2 = arrayList;
                vh3.c g = ok3.g((int) l0.getLong(d3));
                String Q2 = l0.Q(d4);
                String Q3 = l0.Q(d5);
                byte[] blob = l0.getBlob(d6);
                b.C0054b c0054b = androidx.work.b.b;
                androidx.work.b a2 = c0054b.a(blob);
                androidx.work.b a3 = c0054b.a(l0.getBlob(d7));
                long j = l0.getLong(d8);
                long j2 = l0.getLong(d9);
                long j3 = l0.getLong(d10);
                int i4 = (int) l0.getLong(d11);
                int i5 = d3;
                int i6 = d4;
                sb d35 = ok3.d((int) l0.getLong(d12));
                long j4 = l0.getLong(d13);
                long j5 = l0.getLong(d14);
                long j6 = l0.getLong(i3);
                int i7 = d16;
                long j7 = l0.getLong(i7);
                int i8 = d2;
                int i9 = d17;
                boolean z = ((int) l0.getLong(i9)) != 0;
                int i10 = d18;
                int i11 = d5;
                j02 f = ok3.f((int) l0.getLong(i10));
                int i12 = d19;
                int i13 = d6;
                int i14 = (int) l0.getLong(i12);
                int i15 = d20;
                int i16 = (int) l0.getLong(i15);
                int i17 = d21;
                long j8 = l0.getLong(i17);
                int i18 = d22;
                int i19 = (int) l0.getLong(i18);
                int i20 = d23;
                int i21 = (int) l0.getLong(i20);
                int i22 = d24;
                Boolean bool = null;
                String Q4 = l0.isNull(i22) ? null : l0.Q(i22);
                int i23 = d25;
                if (l0.isNull(i23)) {
                    i = i19;
                    i2 = i20;
                    valueOf = null;
                } else {
                    i = i19;
                    i2 = i20;
                    valueOf = Integer.valueOf((int) l0.getLong(i23));
                }
                if (valueOf != null) {
                    bool = Boolean.valueOf(valueOf.intValue() != 0);
                }
                int i24 = d26;
                Boolean bool2 = bool;
                yt1 e = ok3.e((int) l0.getLong(i24));
                int i25 = d27;
                nt1 l = ok3.l(l0.getBlob(i25));
                d26 = i24;
                d27 = i25;
                int i26 = d28;
                boolean z2 = ((int) l0.getLong(i26)) != 0;
                d28 = i26;
                int i27 = d29;
                boolean z3 = ((int) l0.getLong(i27)) != 0;
                int i28 = d30;
                boolean z4 = ((int) l0.getLong(i28)) != 0;
                d30 = i28;
                int i29 = d31;
                int i30 = d32;
                int i31 = d33;
                int i32 = d34;
                d34 = i32;
                arrayList2.add(new aj3(Q, g, Q2, Q3, a2, a3, j, j2, j3, new x60(l, e, z2, z3, z4, ((int) l0.getLong(i29)) != 0, l0.getLong(i30), l0.getLong(i31), ok3.b(l0.getBlob(i32))), i4, d35, j4, j5, j6, j7, z, f, i14, i16, j8, i, i21, Q4, bool2));
                d31 = i29;
                d5 = i11;
                d18 = i10;
                d20 = i15;
                d23 = i2;
                d25 = i23;
                d32 = i30;
                d33 = i31;
                d3 = i5;
                d15 = i3;
                d4 = i6;
                arrayList = arrayList2;
                d2 = i8;
                d16 = i7;
                d17 = i9;
                d21 = i17;
                d22 = i18;
                d24 = i22;
                d29 = i27;
                d6 = i13;
                d19 = i12;
            }
            ArrayList arrayList3 = arrayList;
            l0.close();
            return arrayList3;
        } catch (Throwable th) {
            l0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List q0(String str, vg2 vg2Var) {
        int i;
        int i2;
        Integer valueOf;
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            int d2 = di2.d(l0, "id");
            int d3 = di2.d(l0, "state");
            int d4 = di2.d(l0, "worker_class_name");
            int d5 = di2.d(l0, "input_merger_class_name");
            int d6 = di2.d(l0, "input");
            int d7 = di2.d(l0, "output");
            int d8 = di2.d(l0, "initial_delay");
            int d9 = di2.d(l0, "interval_duration");
            int d10 = di2.d(l0, "flex_duration");
            int d11 = di2.d(l0, "run_attempt_count");
            int d12 = di2.d(l0, "backoff_policy");
            int d13 = di2.d(l0, "backoff_delay_duration");
            int d14 = di2.d(l0, "last_enqueue_time");
            int d15 = di2.d(l0, "minimum_retention_duration");
            int d16 = di2.d(l0, "schedule_requested_at");
            int d17 = di2.d(l0, "run_in_foreground");
            int d18 = di2.d(l0, "out_of_quota_policy");
            int d19 = di2.d(l0, "period_count");
            int d20 = di2.d(l0, "generation");
            int d21 = di2.d(l0, "next_schedule_time_override");
            int d22 = di2.d(l0, "next_schedule_time_override_generation");
            int d23 = di2.d(l0, "stop_reason");
            int d24 = di2.d(l0, "trace_tag");
            int d25 = di2.d(l0, "backoff_on_system_interruptions");
            int d26 = di2.d(l0, "required_network_type");
            int d27 = di2.d(l0, "required_network_request");
            int d28 = di2.d(l0, "requires_charging");
            int d29 = di2.d(l0, "requires_device_idle");
            int d30 = di2.d(l0, "requires_battery_not_low");
            int d31 = di2.d(l0, "requires_storage_not_low");
            int d32 = di2.d(l0, "trigger_content_update_delay");
            int d33 = di2.d(l0, "trigger_max_content_delay");
            int d34 = di2.d(l0, "content_uri_triggers");
            ArrayList arrayList = new ArrayList();
            while (l0.k0()) {
                String Q = l0.Q(d2);
                int i3 = d15;
                ArrayList arrayList2 = arrayList;
                vh3.c g = ok3.g((int) l0.getLong(d3));
                String Q2 = l0.Q(d4);
                String Q3 = l0.Q(d5);
                byte[] blob = l0.getBlob(d6);
                b.C0054b c0054b = androidx.work.b.b;
                androidx.work.b a2 = c0054b.a(blob);
                androidx.work.b a3 = c0054b.a(l0.getBlob(d7));
                long j = l0.getLong(d8);
                long j2 = l0.getLong(d9);
                long j3 = l0.getLong(d10);
                int i4 = (int) l0.getLong(d11);
                int i5 = d3;
                int i6 = d4;
                sb d35 = ok3.d((int) l0.getLong(d12));
                long j4 = l0.getLong(d13);
                long j5 = l0.getLong(d14);
                long j6 = l0.getLong(i3);
                int i7 = d16;
                long j7 = l0.getLong(i7);
                int i8 = d2;
                int i9 = d17;
                boolean z = ((int) l0.getLong(i9)) != 0;
                int i10 = d18;
                int i11 = d5;
                j02 f = ok3.f((int) l0.getLong(i10));
                int i12 = d19;
                int i13 = d6;
                int i14 = (int) l0.getLong(i12);
                int i15 = d20;
                int i16 = (int) l0.getLong(i15);
                int i17 = d21;
                long j8 = l0.getLong(i17);
                int i18 = d22;
                int i19 = (int) l0.getLong(i18);
                int i20 = d23;
                int i21 = (int) l0.getLong(i20);
                int i22 = d24;
                Boolean bool = null;
                String Q4 = l0.isNull(i22) ? null : l0.Q(i22);
                int i23 = d25;
                if (l0.isNull(i23)) {
                    i = i19;
                    i2 = i20;
                    valueOf = null;
                } else {
                    i = i19;
                    i2 = i20;
                    valueOf = Integer.valueOf((int) l0.getLong(i23));
                }
                if (valueOf != null) {
                    bool = Boolean.valueOf(valueOf.intValue() != 0);
                }
                int i24 = d26;
                Boolean bool2 = bool;
                yt1 e = ok3.e((int) l0.getLong(i24));
                int i25 = d27;
                nt1 l = ok3.l(l0.getBlob(i25));
                d26 = i24;
                d27 = i25;
                int i26 = d28;
                boolean z2 = ((int) l0.getLong(i26)) != 0;
                d28 = i26;
                int i27 = d29;
                boolean z3 = ((int) l0.getLong(i27)) != 0;
                int i28 = d30;
                boolean z4 = ((int) l0.getLong(i28)) != 0;
                d30 = i28;
                int i29 = d31;
                int i30 = d32;
                int i31 = d33;
                int i32 = d34;
                d34 = i32;
                arrayList2.add(new aj3(Q, g, Q2, Q3, a2, a3, j, j2, j3, new x60(l, e, z2, z3, z4, ((int) l0.getLong(i29)) != 0, l0.getLong(i30), l0.getLong(i31), ok3.b(l0.getBlob(i32))), i4, d35, j4, j5, j6, j7, z, f, i14, i16, j8, i, i21, Q4, bool2));
                d31 = i29;
                d5 = i11;
                d18 = i10;
                d20 = i15;
                d23 = i2;
                d25 = i23;
                d32 = i30;
                d33 = i31;
                d3 = i5;
                d15 = i3;
                d4 = i6;
                arrayList = arrayList2;
                d2 = i8;
                d16 = i7;
                d17 = i9;
                d21 = i17;
                d22 = i18;
                d24 = i22;
                d29 = i27;
                d6 = i13;
                d19 = i12;
            }
            ArrayList arrayList3 = arrayList;
            l0.close();
            return arrayList3;
        } catch (Throwable th) {
            l0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final vh3.c r0(String str, String str2, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            l0.I(1, str2);
            vh3.c cVar = null;
            if (l0.k0()) {
                Integer valueOf = l0.isNull(0) ? null : Integer.valueOf((int) l0.getLong(0));
                if (valueOf != null) {
                    cVar = ok3.g(valueOf.intValue());
                }
            }
            return cVar;
        } finally {
            l0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List s0(String str, String str2, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            l0.I(1, str2);
            ArrayList arrayList = new ArrayList();
            while (l0.k0()) {
                arrayList.add(l0.Q(0));
            }
            return arrayList;
        } finally {
            l0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final aj3 t0(String str, String str2, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            l0.I(1, str2);
            int d2 = di2.d(l0, "id");
            int d3 = di2.d(l0, "state");
            int d4 = di2.d(l0, "worker_class_name");
            int d5 = di2.d(l0, "input_merger_class_name");
            int d6 = di2.d(l0, "input");
            int d7 = di2.d(l0, "output");
            int d8 = di2.d(l0, "initial_delay");
            int d9 = di2.d(l0, "interval_duration");
            int d10 = di2.d(l0, "flex_duration");
            int d11 = di2.d(l0, "run_attempt_count");
            int d12 = di2.d(l0, "backoff_policy");
            int d13 = di2.d(l0, "backoff_delay_duration");
            int d14 = di2.d(l0, "last_enqueue_time");
            int d15 = di2.d(l0, "minimum_retention_duration");
            int d16 = di2.d(l0, "schedule_requested_at");
            int d17 = di2.d(l0, "run_in_foreground");
            int d18 = di2.d(l0, "out_of_quota_policy");
            int d19 = di2.d(l0, "period_count");
            int d20 = di2.d(l0, "generation");
            int d21 = di2.d(l0, "next_schedule_time_override");
            int d22 = di2.d(l0, "next_schedule_time_override_generation");
            int d23 = di2.d(l0, "stop_reason");
            int d24 = di2.d(l0, "trace_tag");
            int d25 = di2.d(l0, "backoff_on_system_interruptions");
            int d26 = di2.d(l0, "required_network_type");
            int d27 = di2.d(l0, "required_network_request");
            int d28 = di2.d(l0, "requires_charging");
            int d29 = di2.d(l0, "requires_device_idle");
            int d30 = di2.d(l0, "requires_battery_not_low");
            int d31 = di2.d(l0, "requires_storage_not_low");
            int d32 = di2.d(l0, "trigger_content_update_delay");
            int d33 = di2.d(l0, "trigger_max_content_delay");
            int d34 = di2.d(l0, "content_uri_triggers");
            aj3 aj3Var = null;
            Boolean bool = null;
            if (l0.k0()) {
                String Q = l0.Q(d2);
                vh3.c g = ok3.g((int) l0.getLong(d3));
                String Q2 = l0.Q(d4);
                String Q3 = l0.Q(d5);
                byte[] blob = l0.getBlob(d6);
                b.C0054b c0054b = androidx.work.b.b;
                androidx.work.b a2 = c0054b.a(blob);
                androidx.work.b a3 = c0054b.a(l0.getBlob(d7));
                long j = l0.getLong(d8);
                long j2 = l0.getLong(d9);
                long j3 = l0.getLong(d10);
                int i = (int) l0.getLong(d11);
                sb d35 = ok3.d((int) l0.getLong(d12));
                long j4 = l0.getLong(d13);
                long j5 = l0.getLong(d14);
                long j6 = l0.getLong(d15);
                long j7 = l0.getLong(d16);
                boolean z = ((int) l0.getLong(d17)) != 0;
                j02 f = ok3.f((int) l0.getLong(d18));
                int i2 = (int) l0.getLong(d19);
                int i3 = (int) l0.getLong(d20);
                long j8 = l0.getLong(d21);
                int i4 = (int) l0.getLong(d22);
                int i5 = (int) l0.getLong(d23);
                String Q4 = l0.isNull(d24) ? null : l0.Q(d24);
                Integer valueOf = l0.isNull(d25) ? null : Integer.valueOf((int) l0.getLong(d25));
                if (valueOf != null) {
                    bool = Boolean.valueOf(valueOf.intValue() != 0);
                }
                aj3Var = new aj3(Q, g, Q2, Q3, a2, a3, j, j2, j3, new x60(ok3.l(l0.getBlob(d27)), ok3.e((int) l0.getLong(d26)), ((int) l0.getLong(d28)) != 0, ((int) l0.getLong(d29)) != 0, ((int) l0.getLong(d30)) != 0, ((int) l0.getLong(d31)) != 0, l0.getLong(d32), l0.getLong(d33), ok3.b(l0.getBlob(d34))), i, d35, j4, j5, j6, j7, z, f, i2, i3, j8, i4, i5, Q4, bool);
            }
            l0.close();
            return aj3Var;
        } catch (Throwable th) {
            l0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List u0(String str, String str2, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            l0.I(1, str2);
            ArrayList arrayList = new ArrayList();
            while (l0.k0()) {
                arrayList.add(new aj3.b(l0.Q(0), ok3.g((int) l0.getLong(1))));
            }
            return arrayList;
        } finally {
            l0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List v0(String str, List list, gk3 gk3Var, vg2 vg2Var) {
        int i;
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            Iterator it = list.iterator();
            int i2 = 1;
            int i3 = 1;
            while (it.hasNext()) {
                l0.I(i3, (String) it.next());
                i3++;
            }
            z7 z7Var = new z7();
            z7 z7Var2 = new z7();
            while (true) {
                i = 0;
                if (!l0.k0()) {
                    break;
                }
                String Q = l0.Q(0);
                if (!z7Var.containsKey(Q)) {
                    z7Var.put(Q, new ArrayList());
                }
                String Q2 = l0.Q(0);
                if (!z7Var2.containsKey(Q2)) {
                    z7Var2.put(Q2, new ArrayList());
                }
            }
            l0.reset();
            gk3Var.g0(vg2Var, z7Var);
            gk3Var.e0(vg2Var, z7Var2);
            ArrayList arrayList = new ArrayList();
            while (l0.k0()) {
                String Q3 = l0.Q(i);
                vh3.c g = ok3.g((int) l0.getLong(i2));
                androidx.work.b a2 = androidx.work.b.b.a(l0.getBlob(2));
                int i4 = (int) l0.getLong(3);
                int i5 = (int) l0.getLong(4);
                long j = l0.getLong(14);
                long j2 = l0.getLong(15);
                long j3 = l0.getLong(16);
                z7 z7Var3 = z7Var2;
                sb d2 = ok3.d((int) l0.getLong(17));
                long j4 = l0.getLong(18);
                long j5 = l0.getLong(19);
                int i6 = (int) l0.getLong(20);
                long j6 = l0.getLong(21);
                int i7 = (int) l0.getLong(22);
                x60 x60Var = new x60(ok3.l(l0.getBlob(6)), ok3.e((int) l0.getLong(5)), ((int) l0.getLong(7)) != 0, ((int) l0.getLong(8)) != 0, ((int) l0.getLong(9)) != 0, ((int) l0.getLong(10)) != 0, l0.getLong(11), l0.getLong(12), ok3.b(l0.getBlob(13)));
                Object i8 = lh1.i(z7Var, l0.Q(0));
                k61.d(i8, "getValue(...)");
                List list2 = (List) i8;
                Object i9 = lh1.i(z7Var3, l0.Q(0));
                k61.d(i9, "getValue(...)");
                arrayList.add(new aj3.c(Q3, g, a2, j, j2, j3, x60Var, i4, d2, j4, j5, i6, i5, j6, i7, list2, (List) i9));
                z7Var2 = z7Var3;
                i2 = 1;
                i = 0;
            }
            l0.close();
            return arrayList;
        } catch (Throwable th) {
            l0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w0(String str, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            boolean z = false;
            if (l0.k0()) {
                if (((int) l0.getLong(0)) != 0) {
                    z = true;
                }
            }
            return z;
        } finally {
            l0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 x0(String str, String str2, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            l0.I(1, str2);
            l0.k0();
            l0.close();
            return b83.a;
        } catch (Throwable th) {
            l0.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int y0(String str, String str2, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        ci2 l0 = vg2Var.l0(str);
        try {
            l0.I(1, str2);
            l0.k0();
            return wg2.a(vg2Var);
        } finally {
            l0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 z0(gk3 gk3Var, aj3 aj3Var, vg2 vg2Var) {
        k61.e(vg2Var, "_connection");
        gk3Var.b.c(vg2Var, aj3Var);
        return b83.a;
    }

    @Override // defpackage.bj3
    public int A() {
        final String str = "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        return ((Number) eb0.c(this.a, false, true, new nv0() { // from class: ek3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                int B0;
                B0 = gk3.B0(str, (vg2) obj);
                return Integer.valueOf(B0);
            }
        })).intValue();
    }

    @Override // defpackage.bj3
    public void a(final String str) {
        k61.e(str, "id");
        final String str2 = "DELETE FROM workspec WHERE id=?";
        eb0.c(this.a, false, true, new nv0() { // from class: bk3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                b83 j0;
                j0 = gk3.j0(str2, str, (vg2) obj);
                return j0;
            }
        });
    }

    @Override // defpackage.bj3
    public void b(final String str) {
        k61.e(str, "id");
        final String str2 = "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
        eb0.c(this.a, false, true, new nv0() { // from class: uj3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                b83 x0;
                x0 = gk3.x0(str2, str, (vg2) obj);
                return x0;
            }
        });
    }

    @Override // defpackage.bj3
    public int c(final String str, final long j) {
        k61.e(str, "id");
        final String str2 = "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        return ((Number) eb0.c(this.a, false, true, new nv0() { // from class: hj3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                int A0;
                A0 = gk3.A0(str2, j, str, (vg2) obj);
                return Integer.valueOf(A0);
            }
        })).intValue();
    }

    @Override // defpackage.bj3
    public List d(final String str) {
        k61.e(str, "name");
        final String str2 = "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)";
        return (List) eb0.c(this.a, true, false, new nv0() { // from class: fk3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                List u0;
                u0 = gk3.u0(str2, str, (vg2) obj);
                return u0;
            }
        });
    }

    @Override // defpackage.bj3
    public nr0 e() {
        final String str = "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1";
        return is0.a(this.a, false, new String[]{"workspec"}, new nv0() { // from class: ck3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                boolean w0;
                w0 = gk3.w0(str, (vg2) obj);
                return Boolean.valueOf(w0);
            }
        });
    }

    @Override // defpackage.bj3
    public List f(final long j) {
        final String str = "SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC";
        return (List) eb0.c(this.a, true, false, new nv0() { // from class: wj3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                List o0;
                o0 = gk3.o0(str, j, (vg2) obj);
                return o0;
            }
        });
    }

    @Override // defpackage.bj3
    public List g(final int i) {
        final String str = "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))";
        return (List) eb0.c(this.a, true, false, new nv0() { // from class: gj3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                List l0;
                l0 = gk3.l0(str, i, (vg2) obj);
                return l0;
            }
        });
    }

    @Override // defpackage.bj3
    public void h(final String str, final int i) {
        k61.e(str, "id");
        final String str2 = "UPDATE workspec SET stop_reason=? WHERE id=?";
        eb0.c(this.a, false, true, new nv0() { // from class: zj3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                b83 I0;
                I0 = gk3.I0(str2, i, str, (vg2) obj);
                return I0;
            }
        });
    }

    @Override // defpackage.bj3
    public int i(final vh3.c cVar, final String str) {
        k61.e(cVar, "state");
        k61.e(str, "id");
        final String str2 = "UPDATE workspec SET state=? WHERE id=?";
        return ((Number) eb0.c(this.a, false, true, new nv0() { // from class: jj3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                int H0;
                H0 = gk3.H0(str2, cVar, str, (vg2) obj);
                return Integer.valueOf(H0);
            }
        })).intValue();
    }

    @Override // defpackage.bj3
    public List j() {
        final String str = "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1";
        return (List) eb0.c(this.a, true, false, new nv0() { // from class: fj3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                List q0;
                q0 = gk3.q0(str, (vg2) obj);
                return q0;
            }
        });
    }

    @Override // defpackage.bj3
    public void k(final String str, final androidx.work.b bVar) {
        k61.e(str, "id");
        k61.e(bVar, "output");
        final String str2 = "UPDATE workspec SET output=? WHERE id=?";
        eb0.c(this.a, false, true, new nv0() { // from class: qj3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                b83 G0;
                G0 = gk3.G0(str2, bVar, str, (vg2) obj);
                return G0;
            }
        });
    }

    @Override // defpackage.bj3
    public void l(final String str, final long j) {
        k61.e(str, "id");
        final String str2 = "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
        eb0.c(this.a, false, true, new nv0() { // from class: rj3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                b83 F0;
                F0 = gk3.F0(str2, j, str, (vg2) obj);
                return F0;
            }
        });
    }

    @Override // defpackage.bj3
    public List m() {
        final String str = "SELECT * FROM workspec WHERE state=1";
        return (List) eb0.c(this.a, true, false, new nv0() { // from class: ij3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                List p0;
                p0 = gk3.p0(str, (vg2) obj);
                return p0;
            }
        });
    }

    @Override // defpackage.bj3
    public List n(final String str) {
        k61.e(str, "name");
        final String str2 = "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)";
        return (List) eb0.c(this.a, true, false, new nv0() { // from class: lj3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                List s0;
                s0 = gk3.s0(str2, str, (vg2) obj);
                return s0;
            }
        });
    }

    @Override // defpackage.bj3
    public List o() {
        final String str = "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time";
        return (List) eb0.c(this.a, true, false, new nv0() { // from class: yj3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                List m0;
                m0 = gk3.m0(str, (vg2) obj);
                return m0;
            }
        });
    }

    @Override // defpackage.bj3
    public nr0 p(final List list) {
        k61.e(list, "ids");
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (");
        su2.a(sb, list.size());
        sb.append(")");
        final String sb2 = sb.toString();
        k61.d(sb2, "toString(...)");
        return is0.a(this.a, true, new String[]{"WorkTag", "WorkProgress", "workspec"}, new nv0() { // from class: ej3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                List v0;
                v0 = gk3.v0(sb2, list, this, (vg2) obj);
                return v0;
            }
        });
    }

    @Override // defpackage.bj3
    public vh3.c q(final String str) {
        k61.e(str, "id");
        final String str2 = "SELECT state FROM workspec WHERE id=?";
        return (vh3.c) eb0.c(this.a, true, false, new nv0() { // from class: kj3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                vh3.c r0;
                r0 = gk3.r0(str2, str, (vg2) obj);
                return r0;
            }
        });
    }

    @Override // defpackage.bj3
    public aj3 r(final String str) {
        k61.e(str, "id");
        final String str2 = "SELECT * FROM workspec WHERE id=?";
        return (aj3) eb0.c(this.a, true, false, new nv0() { // from class: dj3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                aj3 t0;
                t0 = gk3.t0(str2, str, (vg2) obj);
                return t0;
            }
        });
    }

    @Override // defpackage.bj3
    public int s(final String str) {
        k61.e(str, "id");
        final String str2 = "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        return ((Number) eb0.c(this.a, false, true, new nv0() { // from class: tj3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                int D0;
                D0 = gk3.D0(str2, str, (vg2) obj);
                return Integer.valueOf(D0);
            }
        })).intValue();
    }

    @Override // defpackage.bj3
    public void t(final aj3 aj3Var) {
        k61.e(aj3Var, "workSpec");
        eb0.c(this.a, false, true, new nv0() { // from class: oj3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                b83 z0;
                z0 = gk3.z0(gk3.this, aj3Var, (vg2) obj);
                return z0;
            }
        });
    }

    @Override // defpackage.bj3
    public int u(final String str) {
        k61.e(str, "id");
        final String str2 = "UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?";
        return ((Number) eb0.c(this.a, false, true, new nv0() { // from class: mj3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                int E0;
                E0 = gk3.E0(str2, str, (vg2) obj);
                return Integer.valueOf(E0);
            }
        })).intValue();
    }

    @Override // defpackage.bj3
    public List v(final String str) {
        k61.e(str, "id");
        final String str2 = "SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)";
        return (List) eb0.c(this.a, true, false, new nv0() { // from class: vj3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                List n0;
                n0 = gk3.n0(str2, str, (vg2) obj);
                return n0;
            }
        });
    }

    @Override // defpackage.bj3
    public int w(final String str) {
        k61.e(str, "id");
        final String str2 = "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        return ((Number) eb0.c(this.a, false, true, new nv0() { // from class: xj3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                int y0;
                y0 = gk3.y0(str2, str, (vg2) obj);
                return Integer.valueOf(y0);
            }
        })).intValue();
    }

    @Override // defpackage.bj3
    public int x() {
        final String str = "Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)";
        return ((Number) eb0.c(this.a, true, false, new nv0() { // from class: ak3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                int i0;
                i0 = gk3.i0(str, (vg2) obj);
                return Integer.valueOf(i0);
            }
        })).intValue();
    }

    @Override // defpackage.bj3
    public void y(final String str, final int i) {
        k61.e(str, "id");
        final String str2 = "UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)";
        eb0.c(this.a, false, true, new nv0() { // from class: sj3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                b83 C0;
                C0 = gk3.C0(str2, str, i, (vg2) obj);
                return C0;
            }
        });
    }

    @Override // defpackage.bj3
    public List z(final int i) {
        final String str = "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?";
        return (List) eb0.c(this.a, true, false, new nv0() { // from class: dk3
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                List k0;
                k0 = gk3.k0(str, i, (vg2) obj);
                return k0;
            }
        });
    }
}
