package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import defpackage.a04;
import defpackage.a24;
import defpackage.b24;
import defpackage.bc4;
import defpackage.c24;
import defpackage.f04;
import defpackage.g14;
import defpackage.h24;
import defpackage.j14;
import defpackage.j24;
import defpackage.k14;
import defpackage.k24;
import defpackage.l14;
import defpackage.l24;
import defpackage.o14;
import defpackage.o84;
import defpackage.oi2;
import defpackage.pr3;
import defpackage.q14;
import defpackage.q64;
import defpackage.qz3;
import defpackage.sz3;
import defpackage.w24;
import defpackage.x42;
import defpackage.xz3;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class g9 extends t8 {
    g9(d9 d9Var) {
        super(d9Var);
    }

    static o84 C(o84 o84Var, byte[] bArr) {
        q64 a = q64.a();
        return a != null ? o84Var.b(bArr, a) : o84Var.c(bArr);
    }

    static List H(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            long j = 0;
            for (int i2 = 0; i2 < 64; i2++) {
                int i3 = (i * 64) + i2;
                if (i3 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i3)) {
                    j |= 1 << i2;
                }
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    static boolean L(List list, int i) {
        if (i < list.size() * 64) {
            return ((1 << (i % 64)) & ((Long) list.get(i / 64)).longValue()) != 0;
        }
        return false;
    }

    static boolean N(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    static final void P(k14 k14Var, String str, Object obj) {
        List J = k14Var.J();
        int i = 0;
        while (true) {
            if (i >= J.size()) {
                i = -1;
                break;
            } else if (str.equals(((q14) J.get(i)).F())) {
                break;
            } else {
                i++;
            }
        }
        o14 D = q14.D();
        D.D(str);
        if (obj instanceof Long) {
            D.C(((Long) obj).longValue());
        }
        if (i >= 0) {
            k14Var.D(i, D);
        } else {
            k14Var.y(D);
        }
    }

    static final boolean m(zzaw zzawVar, zzq zzqVar) {
        x42.l(zzawVar);
        x42.l(zzqVar);
        return (TextUtils.isEmpty(zzqVar.n) && TextUtils.isEmpty(zzqVar.C)) ? false : true;
    }

    static final q14 n(l14 l14Var, String str) {
        for (q14 q14Var : l14Var.H()) {
            if (q14Var.F().equals(str)) {
                return q14Var;
            }
        }
        return null;
    }

    static final Object o(l14 l14Var, String str) {
        q14 n = n(l14Var, str);
        if (n == null) {
            return null;
        }
        if (n.W()) {
            return n.G();
        }
        if (n.U()) {
            return Long.valueOf(n.C());
        }
        if (n.S()) {
            return Double.valueOf(n.z());
        }
        if (n.B() <= 0) {
            return null;
        }
        List<q14> H = n.H();
        ArrayList arrayList = new ArrayList();
        for (q14 q14Var : H) {
            if (q14Var != null) {
                Bundle bundle = new Bundle();
                for (q14 q14Var2 : q14Var.H()) {
                    if (q14Var2.W()) {
                        bundle.putString(q14Var2.F(), q14Var2.G());
                    } else if (q14Var2.U()) {
                        bundle.putLong(q14Var2.F(), q14Var2.C());
                    } else if (q14Var2.S()) {
                        bundle.putDouble(q14Var2.F(), q14Var2.z());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    private final void p(StringBuilder sb, int i, List list) {
        if (list == null) {
            return;
        }
        int i2 = i + 1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            q14 q14Var = (q14) it.next();
            if (q14Var != null) {
                r(sb, i2);
                sb.append("param {\n");
                u(sb, i2, "name", q14Var.V() ? this.a.D().e(q14Var.F()) : null);
                u(sb, i2, "string_value", q14Var.W() ? q14Var.G() : null);
                u(sb, i2, "int_value", q14Var.U() ? Long.valueOf(q14Var.C()) : null);
                u(sb, i2, "double_value", q14Var.S() ? Double.valueOf(q14Var.z()) : null);
                if (q14Var.B() > 0) {
                    p(sb, i2, q14Var.H());
                }
                r(sb, i2);
                sb.append("}\n");
            }
        }
    }

    private final void q(StringBuilder sb, int i, sz3 sz3Var) {
        String str;
        if (sz3Var == null) {
            return;
        }
        r(sb, i);
        sb.append("filter {\n");
        if (sz3Var.G()) {
            u(sb, i, "complement", Boolean.valueOf(sz3Var.F()));
        }
        if (sz3Var.I()) {
            u(sb, i, "param_name", this.a.D().e(sz3Var.D()));
        }
        if (sz3Var.J()) {
            int i2 = i + 1;
            f04 C = sz3Var.C();
            if (C != null) {
                r(sb, i2);
                sb.append("string_filter {\n");
                if (C.H()) {
                    switch (C.I()) {
                        case 1:
                            str = "UNKNOWN_MATCH_TYPE";
                            break;
                        case 2:
                            str = "REGEXP";
                            break;
                        case 3:
                            str = "BEGINS_WITH";
                            break;
                        case 4:
                            str = "ENDS_WITH";
                            break;
                        case 5:
                            str = "PARTIAL";
                            break;
                        case 6:
                            str = "EXACT";
                            break;
                        default:
                            str = "IN_LIST";
                            break;
                    }
                    u(sb, i2, "match_type", str);
                }
                if (C.G()) {
                    u(sb, i2, "expression", C.C());
                }
                if (C.F()) {
                    u(sb, i2, "case_sensitive", Boolean.valueOf(C.E()));
                }
                if (C.z() > 0) {
                    r(sb, i + 2);
                    sb.append("expression_list {\n");
                    for (String str2 : C.D()) {
                        r(sb, i + 3);
                        sb.append(str2);
                        sb.append("\n");
                    }
                    sb.append("}\n");
                }
                r(sb, i2);
                sb.append("}\n");
            }
        }
        if (sz3Var.H()) {
            v(sb, i + 1, "number_filter", sz3Var.B());
        }
        r(sb, i);
        sb.append("}\n");
    }

    private static final void r(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
    }

    private static final String s(boolean z, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("Dynamic ");
        }
        if (z2) {
            sb.append("Sequence ");
        }
        if (z3) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    private static final void t(StringBuilder sb, int i, String str, h24 h24Var) {
        if (h24Var == null) {
            return;
        }
        r(sb, 3);
        sb.append(str);
        sb.append(" {\n");
        if (h24Var.A() != 0) {
            r(sb, 4);
            sb.append("results: ");
            int i2 = 0;
            for (Long l : h24Var.J()) {
                int i3 = i2 + 1;
                if (i2 != 0) {
                    sb.append(", ");
                }
                sb.append(l);
                i2 = i3;
            }
            sb.append('\n');
        }
        if (h24Var.C() != 0) {
            r(sb, 4);
            sb.append("status: ");
            int i4 = 0;
            for (Long l2 : h24Var.L()) {
                int i5 = i4 + 1;
                if (i4 != 0) {
                    sb.append(", ");
                }
                sb.append(l2);
                i4 = i5;
            }
            sb.append('\n');
        }
        if (h24Var.z() != 0) {
            r(sb, 4);
            sb.append("dynamic_filter_timestamps: {");
            int i6 = 0;
            for (j14 j14Var : h24Var.I()) {
                int i7 = i6 + 1;
                if (i6 != 0) {
                    sb.append(", ");
                }
                sb.append(j14Var.G() ? Integer.valueOf(j14Var.z()) : null);
                sb.append(":");
                sb.append(j14Var.F() ? Long.valueOf(j14Var.A()) : null);
                i6 = i7;
            }
            sb.append("}\n");
        }
        if (h24Var.B() != 0) {
            r(sb, 4);
            sb.append("sequence_filter_timestamps: {");
            int i8 = 0;
            for (j24 j24Var : h24Var.K()) {
                int i9 = i8 + 1;
                if (i8 != 0) {
                    sb.append(", ");
                }
                sb.append(j24Var.H() ? Integer.valueOf(j24Var.A()) : null);
                sb.append(": [");
                Iterator it = j24Var.E().iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    long longValue = ((Long) it.next()).longValue();
                    int i11 = i10 + 1;
                    if (i10 != 0) {
                        sb.append(", ");
                    }
                    sb.append(longValue);
                    i10 = i11;
                }
                sb.append("]");
                i8 = i9;
            }
            sb.append("}\n");
        }
        r(sb, 3);
        sb.append("}\n");
    }

    private static final void u(StringBuilder sb, int i, String str, Object obj) {
        if (obj == null) {
            return;
        }
        r(sb, i + 1);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    private static final void v(StringBuilder sb, int i, String str, xz3 xz3Var) {
        if (xz3Var == null) {
            return;
        }
        r(sb, i);
        sb.append(str);
        sb.append(" {\n");
        if (xz3Var.F()) {
            int K = xz3Var.K();
            u(sb, i, "comparison_type", K != 1 ? K != 2 ? K != 3 ? K != 4 ? "BETWEEN" : "EQUAL" : "GREATER_THAN" : "LESS_THAN" : "UNKNOWN_COMPARISON_TYPE");
        }
        if (xz3Var.H()) {
            u(sb, i, "match_as_float", Boolean.valueOf(xz3Var.E()));
        }
        if (xz3Var.G()) {
            u(sb, i, "comparison_value", xz3Var.B());
        }
        if (xz3Var.J()) {
            u(sb, i, "min_comparison_value", xz3Var.D());
        }
        if (xz3Var.I()) {
            u(sb, i, "max_comparison_value", xz3Var.C());
        }
        r(sb, i);
        sb.append("}\n");
    }

    static int w(b24 b24Var, String str) {
        if (b24Var != null) {
            for (int i = 0; i < b24Var.p0(); i++) {
                if (str.equals(b24Var.j0(i).E())) {
                    return i;
                }
            }
        }
        return -1;
    }

    final zzaw A(pr3 pr3Var) {
        Object obj;
        Bundle y = y(pr3Var.e(), true);
        String obj2 = (!y.containsKey("_o") || (obj = y.get("_o")) == null) ? "app" : obj.toString();
        String b = w24.b(pr3Var.d());
        if (b == null) {
            b = pr3Var.d();
        }
        return new zzaw(b, new zzau(y), obj2, pr3Var.a());
    }

    final l14 B(p pVar) {
        k14 D = l14.D();
        D.F(pVar.e);
        r rVar = new r(pVar.f);
        while (rVar.hasNext()) {
            String next = rVar.next();
            o14 D2 = q14.D();
            D2.D(next);
            Object r0 = pVar.f.r0(next);
            x42.l(r0);
            J(D2, r0);
            D.y(D2);
        }
        return (l14) D.r();
    }

    final String D(a24 a24Var) {
        if (a24Var == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nbatch {\n");
        for (c24 c24Var : a24Var.C()) {
            if (c24Var != null) {
                r(sb, 1);
                sb.append("bundle {\n");
                if (c24Var.m1()) {
                    u(sb, 1, "protocol_version", Integer.valueOf(c24Var.v1()));
                }
                bc4.c();
                if (this.a.z().B(null, z2.t0) && c24Var.p1()) {
                    u(sb, 1, "session_stitching_token", c24Var.J());
                }
                u(sb, 1, "platform", c24Var.H());
                if (c24Var.i1()) {
                    u(sb, 1, "gmp_version", Long.valueOf(c24Var.D1()));
                }
                if (c24Var.t1()) {
                    u(sb, 1, "uploading_gmp_version", Long.valueOf(c24Var.I1()));
                }
                if (c24Var.g1()) {
                    u(sb, 1, "dynamite_version", Long.valueOf(c24Var.B1()));
                }
                if (c24Var.d1()) {
                    u(sb, 1, "config_version", Long.valueOf(c24Var.z1()));
                }
                u(sb, 1, "gmp_app_id", c24Var.E());
                u(sb, 1, "admob_app_id", c24Var.N1());
                u(sb, 1, "app_id", c24Var.O1());
                u(sb, 1, "app_version", c24Var.z());
                if (c24Var.y0()) {
                    u(sb, 1, "app_version_major", Integer.valueOf(c24Var.Z()));
                }
                u(sb, 1, "firebase_instance_id", c24Var.D());
                if (c24Var.f1()) {
                    u(sb, 1, "dev_cert_hash", Long.valueOf(c24Var.A1()));
                }
                u(sb, 1, "app_store", c24Var.Q1());
                if (c24Var.s1()) {
                    u(sb, 1, "upload_timestamp_millis", Long.valueOf(c24Var.H1()));
                }
                if (c24Var.q1()) {
                    u(sb, 1, "start_timestamp_millis", Long.valueOf(c24Var.G1()));
                }
                if (c24Var.h1()) {
                    u(sb, 1, "end_timestamp_millis", Long.valueOf(c24Var.C1()));
                }
                if (c24Var.l1()) {
                    u(sb, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(c24Var.F1()));
                }
                if (c24Var.k1()) {
                    u(sb, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(c24Var.E1()));
                }
                u(sb, 1, "app_instance_id", c24Var.P1());
                u(sb, 1, "resettable_device_id", c24Var.I());
                u(sb, 1, "ds_id", c24Var.C());
                if (c24Var.j1()) {
                    u(sb, 1, "limited_ad_tracking", Boolean.valueOf(c24Var.w0()));
                }
                u(sb, 1, "os_version", c24Var.G());
                u(sb, 1, "device_model", c24Var.B());
                u(sb, 1, "user_default_language", c24Var.K());
                if (c24Var.r1()) {
                    u(sb, 1, "time_zone_offset_minutes", Integer.valueOf(c24Var.x1()));
                }
                if (c24Var.z0()) {
                    u(sb, 1, "bundle_sequential_index", Integer.valueOf(c24Var.a1()));
                }
                if (c24Var.o1()) {
                    u(sb, 1, "service_upload", Boolean.valueOf(c24Var.x0()));
                }
                u(sb, 1, "health_monitor", c24Var.F());
                if (c24Var.n1()) {
                    u(sb, 1, "retry_counter", Integer.valueOf(c24Var.w1()));
                }
                if (c24Var.e1()) {
                    u(sb, 1, "consent_signals", c24Var.A());
                }
                List<l24> N = c24Var.N();
                if (N != null) {
                    for (l24 l24Var : N) {
                        if (l24Var != null) {
                            r(sb, 2);
                            sb.append("user_property {\n");
                            u(sb, 2, "set_timestamp_millis", l24Var.Q() ? Long.valueOf(l24Var.B()) : null);
                            u(sb, 2, "name", this.a.D().f(l24Var.E()));
                            u(sb, 2, "string_value", l24Var.F());
                            u(sb, 2, "int_value", l24Var.P() ? Long.valueOf(l24Var.A()) : null);
                            u(sb, 2, "double_value", l24Var.O() ? Double.valueOf(l24Var.z()) : null);
                            r(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<g14> L = c24Var.L();
                if (L != null) {
                    for (g14 g14Var : L) {
                        if (g14Var != null) {
                            r(sb, 2);
                            sb.append("audience_membership {\n");
                            if (g14Var.J()) {
                                u(sb, 2, "audience_id", Integer.valueOf(g14Var.z()));
                            }
                            if (g14Var.K()) {
                                u(sb, 2, "new_audience", Boolean.valueOf(g14Var.I()));
                            }
                            t(sb, 2, "current_data", g14Var.C());
                            if (g14Var.L()) {
                                t(sb, 2, "previous_data", g14Var.D());
                            }
                            r(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<l14> M = c24Var.M();
                if (M != null) {
                    for (l14 l14Var : M) {
                        if (l14Var != null) {
                            r(sb, 2);
                            sb.append("event {\n");
                            u(sb, 2, "name", this.a.D().d(l14Var.G()));
                            if (l14Var.S()) {
                                u(sb, 2, "timestamp_millis", Long.valueOf(l14Var.C()));
                            }
                            if (l14Var.R()) {
                                u(sb, 2, "previous_timestamp_millis", Long.valueOf(l14Var.B()));
                            }
                            if (l14Var.Q()) {
                                u(sb, 2, "count", Integer.valueOf(l14Var.z()));
                            }
                            if (l14Var.A() != 0) {
                                p(sb, 2, l14Var.H());
                            }
                            r(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                r(sb, 1);
                sb.append("}\n");
            }
        }
        sb.append("}\n");
        return sb.toString();
    }

    final String E(qz3 qz3Var) {
        if (qz3Var == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nevent_filter {\n");
        if (qz3Var.N()) {
            u(sb, 0, "filter_id", Integer.valueOf(qz3Var.A()));
        }
        u(sb, 0, "event_name", this.a.D().d(qz3Var.F()));
        String s = s(qz3Var.J(), qz3Var.K(), qz3Var.L());
        if (!s.isEmpty()) {
            u(sb, 0, "filter_type", s);
        }
        if (qz3Var.M()) {
            v(sb, 1, "event_count_filter", qz3Var.E());
        }
        if (qz3Var.z() > 0) {
            sb.append("  filters {\n");
            Iterator it = qz3Var.G().iterator();
            while (it.hasNext()) {
                q(sb, 2, (sz3) it.next());
            }
        }
        r(sb, 1);
        sb.append("}\n}\n");
        return sb.toString();
    }

    final String F(a04 a04Var) {
        if (a04Var == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nproperty_filter {\n");
        if (a04Var.I()) {
            u(sb, 0, "filter_id", Integer.valueOf(a04Var.z()));
        }
        u(sb, 0, "property_name", this.a.D().f(a04Var.D()));
        String s = s(a04Var.F(), a04Var.G(), a04Var.H());
        if (!s.isEmpty()) {
            u(sb, 0, "filter_type", s);
        }
        q(sb, 1, a04Var.A());
        sb.append("}\n");
        return sb.toString();
    }

    final List G(List list, List list2) {
        int i;
        ArrayList arrayList = new ArrayList(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                this.a.b().w().b("Ignoring negative bit index to be cleared", num);
            } else {
                int intValue = num.intValue() / 64;
                if (intValue >= arrayList.size()) {
                    this.a.b().w().c("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(intValue, Long.valueOf(((Long) arrayList.get(intValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i2 = size2;
            i = size;
            size = i2;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
    
        r5 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if (r4 == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        r3 = (android.os.Parcelable[]) r3;
        r4 = r3.length;
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
    
        if (r7 >= r4) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
    
        r8 = r3[r7];
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if ((r8 instanceof android.os.Bundle) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        r5.add(I((android.os.Bundle) r8, false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0080, code lost:
    
        r0.put(r2, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
    
        if ((r3 instanceof java.util.ArrayList) == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0056, code lost:
    
        r3 = (java.util.ArrayList) r3;
        r4 = r3.size();
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005d, code lost:
    
        if (r7 >= r4) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005f, code lost:
    
        r8 = r3.get(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0065, code lost:
    
        if ((r8 instanceof android.os.Bundle) == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0067, code lost:
    
        r5.add(I((android.os.Bundle) r8, false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0070, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0075, code lost:
    
        if ((r3 instanceof android.os.Bundle) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0077, code lost:
    
        r5.add(I((android.os.Bundle) r3, false));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final java.util.Map I(android.os.Bundle r11, boolean r12) {
        /*
            r10 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.Set r1 = r11.keySet()
            java.util.Iterator r1 = r1.iterator()
        Ld:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L84
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r11.get(r2)
            boolean r4 = r3 instanceof android.os.Parcelable[]
            if (r4 != 0) goto L30
            boolean r5 = r3 instanceof java.util.ArrayList
            if (r5 != 0) goto L30
            boolean r5 = r3 instanceof android.os.Bundle
            if (r5 == 0) goto L2a
            goto L30
        L2a:
            if (r3 == 0) goto Ld
            r0.put(r2, r3)
            goto Ld
        L30:
            if (r12 == 0) goto Ld
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r6 = 0
            if (r4 == 0) goto L52
            android.os.Parcelable[] r3 = (android.os.Parcelable[]) r3
            int r4 = r3.length
            r7 = r6
        L3e:
            if (r7 >= r4) goto L80
            r8 = r3[r7]
            boolean r9 = r8 instanceof android.os.Bundle
            if (r9 == 0) goto L4f
            android.os.Bundle r8 = (android.os.Bundle) r8
            java.util.Map r8 = r10.I(r8, r6)
            r5.add(r8)
        L4f:
            int r7 = r7 + 1
            goto L3e
        L52:
            boolean r4 = r3 instanceof java.util.ArrayList
            if (r4 == 0) goto L73
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r4 = r3.size()
            r7 = r6
        L5d:
            if (r7 >= r4) goto L80
            java.lang.Object r8 = r3.get(r7)
            boolean r9 = r8 instanceof android.os.Bundle
            if (r9 == 0) goto L70
            android.os.Bundle r8 = (android.os.Bundle) r8
            java.util.Map r8 = r10.I(r8, r6)
            r5.add(r8)
        L70:
            int r7 = r7 + 1
            goto L5d
        L73:
            boolean r4 = r3 instanceof android.os.Bundle
            if (r4 == 0) goto L80
            android.os.Bundle r3 = (android.os.Bundle) r3
            java.util.Map r3 = r10.I(r3, r6)
            r5.add(r3)
        L80:
            r0.put(r2, r5)
            goto Ld
        L84:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.g9.I(android.os.Bundle, boolean):java.util.Map");
    }

    final void J(o14 o14Var, Object obj) {
        x42.l(obj);
        o14Var.A();
        o14Var.y();
        o14Var.x();
        o14Var.z();
        if (obj instanceof String) {
            o14Var.E((String) obj);
            return;
        }
        if (obj instanceof Long) {
            o14Var.C(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            o14Var.B(((Double) obj).doubleValue());
            return;
        }
        if (!(obj instanceof Bundle[])) {
            this.a.b().r().b("Ignoring invalid (type) event param value", obj);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                o14 D = q14.D();
                for (String str : bundle.keySet()) {
                    o14 D2 = q14.D();
                    D2.D(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        D2.C(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        D2.E((String) obj2);
                    } else if (obj2 instanceof Double) {
                        D2.B(((Double) obj2).doubleValue());
                    }
                    D.w(D2);
                }
                if (D.u() > 0) {
                    arrayList.add((q14) D.r());
                }
            }
        }
        o14Var.v(arrayList);
    }

    final void K(k24 k24Var, Object obj) {
        x42.l(obj);
        k24Var.w();
        k24Var.v();
        k24Var.u();
        if (obj instanceof String) {
            k24Var.B((String) obj);
            return;
        }
        if (obj instanceof Long) {
            k24Var.y(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            k24Var.x(((Double) obj).doubleValue());
        } else {
            this.a.b().r().b("Ignoring invalid (type) user attribute value", obj);
        }
    }

    final boolean M(long j, long j2) {
        return j == 0 || j2 <= 0 || Math.abs(this.a.c().a() - j) > j2;
    }

    final byte[] O(byte[] bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            this.a.b().r().b("Failed to gzip content", e);
            throw e;
        }
    }

    @Override // com.google.android.gms.measurement.internal.t8
    protected final boolean l() {
        return false;
    }

    final long x(byte[] bArr) {
        x42.l(bArr);
        this.a.N().h();
        MessageDigest t = k9.t();
        if (t != null) {
            return k9.q0(t.digest(bArr));
        }
        this.a.b().r().a("Failed to get MD5");
        return 0L;
    }

    final Bundle y(Map map, boolean z) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    arrayList2.add(y((Map) arrayList.get(i), false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    final Parcelable z(byte[] bArr, Parcelable.Creator creator) {
        if (bArr == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        try {
            obtain.unmarshall(bArr, 0, bArr.length);
            obtain.setDataPosition(0);
            return (Parcelable) creator.createFromParcel(obtain);
        } catch (oi2.a unused) {
            this.a.b().r().a("Failed to load parcelable from buffer");
            return null;
        } finally {
            obtain.recycle();
        }
    }
}
