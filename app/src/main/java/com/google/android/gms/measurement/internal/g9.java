package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import defpackage.bk3;
import defpackage.cl3;
import defpackage.dm3;
import defpackage.fl3;
import defpackage.fm3;
import defpackage.gl3;
import defpackage.gm3;
import defpackage.hl3;
import defpackage.hm3;
import defpackage.kl3;
import defpackage.kw1;
import defpackage.lb3;
import defpackage.ls3;
import defpackage.mj3;
import defpackage.ml3;
import defpackage.nq3;
import defpackage.oj3;
import defpackage.sm3;
import defpackage.tj3;
import defpackage.wj3;
import defpackage.wl3;
import defpackage.xl3;
import defpackage.y72;
import defpackage.yl3;
import defpackage.yv3;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class g9 extends t8 {
    g9(d9 d9Var) {
        super(d9Var);
    }

    static ls3 C(ls3 ls3Var, byte[] bArr) {
        nq3 a = nq3.a();
        return a != null ? ls3Var.a(bArr, a) : ls3Var.c(bArr);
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

    static final void P(gl3 gl3Var, String str, Object obj) {
        List I = gl3Var.I();
        int i = 0;
        while (true) {
            if (i >= I.size()) {
                i = -1;
                break;
            } else if (str.equals(((ml3) I.get(i)).F())) {
                break;
            } else {
                i++;
            }
        }
        kl3 D = ml3.D();
        D.C(str);
        if (obj instanceof Long) {
            D.B(((Long) obj).longValue());
        }
        if (i >= 0) {
            gl3Var.C(i, D);
        } else {
            gl3Var.x(D);
        }
    }

    static final boolean m(zzaw zzawVar, zzq zzqVar) {
        kw1.l(zzawVar);
        kw1.l(zzqVar);
        return (TextUtils.isEmpty(zzqVar.n) && TextUtils.isEmpty(zzqVar.C)) ? false : true;
    }

    static final ml3 n(hl3 hl3Var, String str) {
        for (ml3 ml3Var : hl3Var.H()) {
            if (ml3Var.F().equals(str)) {
                return ml3Var;
            }
        }
        return null;
    }

    static final Object o(hl3 hl3Var, String str) {
        ml3 n = n(hl3Var, str);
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
        List<ml3> H = n.H();
        ArrayList arrayList = new ArrayList();
        for (ml3 ml3Var : H) {
            if (ml3Var != null) {
                Bundle bundle = new Bundle();
                for (ml3 ml3Var2 : ml3Var.H()) {
                    if (ml3Var2.W()) {
                        bundle.putString(ml3Var2.F(), ml3Var2.G());
                    } else if (ml3Var2.U()) {
                        bundle.putLong(ml3Var2.F(), ml3Var2.C());
                    } else if (ml3Var2.S()) {
                        bundle.putDouble(ml3Var2.F(), ml3Var2.z());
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
            ml3 ml3Var = (ml3) it.next();
            if (ml3Var != null) {
                r(sb, i2);
                sb.append("param {\n");
                u(sb, i2, "name", ml3Var.V() ? this.a.D().e(ml3Var.F()) : null);
                u(sb, i2, "string_value", ml3Var.W() ? ml3Var.G() : null);
                u(sb, i2, "int_value", ml3Var.U() ? Long.valueOf(ml3Var.C()) : null);
                u(sb, i2, "double_value", ml3Var.S() ? Double.valueOf(ml3Var.z()) : null);
                if (ml3Var.B() > 0) {
                    p(sb, i2, ml3Var.H());
                }
                r(sb, i2);
                sb.append("}\n");
            }
        }
    }

    private final void q(StringBuilder sb, int i, oj3 oj3Var) {
        String str;
        if (oj3Var == null) {
            return;
        }
        r(sb, i);
        sb.append("filter {\n");
        if (oj3Var.G()) {
            u(sb, i, "complement", Boolean.valueOf(oj3Var.F()));
        }
        if (oj3Var.I()) {
            u(sb, i, "param_name", this.a.D().e(oj3Var.D()));
        }
        if (oj3Var.J()) {
            int i2 = i + 1;
            bk3 C = oj3Var.C();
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
        if (oj3Var.H()) {
            v(sb, i + 1, "number_filter", oj3Var.B());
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

    private static final void t(StringBuilder sb, int i, String str, dm3 dm3Var) {
        if (dm3Var == null) {
            return;
        }
        r(sb, 3);
        sb.append(str);
        sb.append(" {\n");
        if (dm3Var.A() != 0) {
            r(sb, 4);
            sb.append("results: ");
            int i2 = 0;
            for (Long l : dm3Var.J()) {
                int i3 = i2 + 1;
                if (i2 != 0) {
                    sb.append(", ");
                }
                sb.append(l);
                i2 = i3;
            }
            sb.append('\n');
        }
        if (dm3Var.C() != 0) {
            r(sb, 4);
            sb.append("status: ");
            int i4 = 0;
            for (Long l2 : dm3Var.L()) {
                int i5 = i4 + 1;
                if (i4 != 0) {
                    sb.append(", ");
                }
                sb.append(l2);
                i4 = i5;
            }
            sb.append('\n');
        }
        if (dm3Var.z() != 0) {
            r(sb, 4);
            sb.append("dynamic_filter_timestamps: {");
            int i6 = 0;
            for (fl3 fl3Var : dm3Var.I()) {
                int i7 = i6 + 1;
                if (i6 != 0) {
                    sb.append(", ");
                }
                sb.append(fl3Var.G() ? Integer.valueOf(fl3Var.z()) : null);
                sb.append(":");
                sb.append(fl3Var.F() ? Long.valueOf(fl3Var.A()) : null);
                i6 = i7;
            }
            sb.append("}\n");
        }
        if (dm3Var.B() != 0) {
            r(sb, 4);
            sb.append("sequence_filter_timestamps: {");
            int i8 = 0;
            for (fm3 fm3Var : dm3Var.K()) {
                int i9 = i8 + 1;
                if (i8 != 0) {
                    sb.append(", ");
                }
                sb.append(fm3Var.H() ? Integer.valueOf(fm3Var.A()) : null);
                sb.append(": [");
                Iterator it = fm3Var.E().iterator();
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

    private static final void v(StringBuilder sb, int i, String str, tj3 tj3Var) {
        if (tj3Var == null) {
            return;
        }
        r(sb, i);
        sb.append(str);
        sb.append(" {\n");
        if (tj3Var.F()) {
            int K = tj3Var.K();
            u(sb, i, "comparison_type", K != 1 ? K != 2 ? K != 3 ? K != 4 ? "BETWEEN" : "EQUAL" : "GREATER_THAN" : "LESS_THAN" : "UNKNOWN_COMPARISON_TYPE");
        }
        if (tj3Var.H()) {
            u(sb, i, "match_as_float", Boolean.valueOf(tj3Var.E()));
        }
        if (tj3Var.G()) {
            u(sb, i, "comparison_value", tj3Var.B());
        }
        if (tj3Var.J()) {
            u(sb, i, "min_comparison_value", tj3Var.D());
        }
        if (tj3Var.I()) {
            u(sb, i, "max_comparison_value", tj3Var.C());
        }
        r(sb, i);
        sb.append("}\n");
    }

    static int w(xl3 xl3Var, String str) {
        if (xl3Var != null) {
            for (int i = 0; i < xl3Var.o0(); i++) {
                if (str.equals(xl3Var.i0(i).E())) {
                    return i;
                }
            }
        }
        return -1;
    }

    final zzaw A(lb3 lb3Var) {
        Object obj;
        Bundle y = y(lb3Var.e(), true);
        String obj2 = (!y.containsKey("_o") || (obj = y.get("_o")) == null) ? "app" : obj.toString();
        String b = sm3.b(lb3Var.d());
        if (b == null) {
            b = lb3Var.d();
        }
        return new zzaw(b, new zzau(y), obj2, lb3Var.a());
    }

    final hl3 B(p pVar) {
        gl3 D = hl3.D();
        D.E(pVar.e);
        r rVar = new r(pVar.f);
        while (rVar.hasNext()) {
            String next = rVar.next();
            kl3 D2 = ml3.D();
            D2.C(next);
            Object j0 = pVar.f.j0(next);
            kw1.l(j0);
            J(D2, j0);
            D.x(D2);
        }
        return (hl3) D.q();
    }

    final String D(wl3 wl3Var) {
        if (wl3Var == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nbatch {\n");
        for (yl3 yl3Var : wl3Var.C()) {
            if (yl3Var != null) {
                r(sb, 1);
                sb.append("bundle {\n");
                if (yl3Var.m1()) {
                    u(sb, 1, "protocol_version", Integer.valueOf(yl3Var.v1()));
                }
                yv3.c();
                if (this.a.z().B(null, z2.t0) && yl3Var.p1()) {
                    u(sb, 1, "session_stitching_token", yl3Var.J());
                }
                u(sb, 1, "platform", yl3Var.H());
                if (yl3Var.i1()) {
                    u(sb, 1, "gmp_version", Long.valueOf(yl3Var.D1()));
                }
                if (yl3Var.t1()) {
                    u(sb, 1, "uploading_gmp_version", Long.valueOf(yl3Var.I1()));
                }
                if (yl3Var.g1()) {
                    u(sb, 1, "dynamite_version", Long.valueOf(yl3Var.B1()));
                }
                if (yl3Var.d1()) {
                    u(sb, 1, "config_version", Long.valueOf(yl3Var.z1()));
                }
                u(sb, 1, "gmp_app_id", yl3Var.E());
                u(sb, 1, "admob_app_id", yl3Var.N1());
                u(sb, 1, "app_id", yl3Var.O1());
                u(sb, 1, "app_version", yl3Var.z());
                if (yl3Var.y0()) {
                    u(sb, 1, "app_version_major", Integer.valueOf(yl3Var.Z()));
                }
                u(sb, 1, "firebase_instance_id", yl3Var.D());
                if (yl3Var.f1()) {
                    u(sb, 1, "dev_cert_hash", Long.valueOf(yl3Var.A1()));
                }
                u(sb, 1, "app_store", yl3Var.Q1());
                if (yl3Var.s1()) {
                    u(sb, 1, "upload_timestamp_millis", Long.valueOf(yl3Var.H1()));
                }
                if (yl3Var.q1()) {
                    u(sb, 1, "start_timestamp_millis", Long.valueOf(yl3Var.G1()));
                }
                if (yl3Var.h1()) {
                    u(sb, 1, "end_timestamp_millis", Long.valueOf(yl3Var.C1()));
                }
                if (yl3Var.l1()) {
                    u(sb, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(yl3Var.F1()));
                }
                if (yl3Var.k1()) {
                    u(sb, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(yl3Var.E1()));
                }
                u(sb, 1, "app_instance_id", yl3Var.P1());
                u(sb, 1, "resettable_device_id", yl3Var.I());
                u(sb, 1, "ds_id", yl3Var.C());
                if (yl3Var.j1()) {
                    u(sb, 1, "limited_ad_tracking", Boolean.valueOf(yl3Var.w0()));
                }
                u(sb, 1, "os_version", yl3Var.G());
                u(sb, 1, "device_model", yl3Var.B());
                u(sb, 1, "user_default_language", yl3Var.K());
                if (yl3Var.r1()) {
                    u(sb, 1, "time_zone_offset_minutes", Integer.valueOf(yl3Var.x1()));
                }
                if (yl3Var.z0()) {
                    u(sb, 1, "bundle_sequential_index", Integer.valueOf(yl3Var.a1()));
                }
                if (yl3Var.o1()) {
                    u(sb, 1, "service_upload", Boolean.valueOf(yl3Var.x0()));
                }
                u(sb, 1, "health_monitor", yl3Var.F());
                if (yl3Var.n1()) {
                    u(sb, 1, "retry_counter", Integer.valueOf(yl3Var.w1()));
                }
                if (yl3Var.e1()) {
                    u(sb, 1, "consent_signals", yl3Var.A());
                }
                List<hm3> N = yl3Var.N();
                if (N != null) {
                    for (hm3 hm3Var : N) {
                        if (hm3Var != null) {
                            r(sb, 2);
                            sb.append("user_property {\n");
                            u(sb, 2, "set_timestamp_millis", hm3Var.Q() ? Long.valueOf(hm3Var.B()) : null);
                            u(sb, 2, "name", this.a.D().f(hm3Var.E()));
                            u(sb, 2, "string_value", hm3Var.F());
                            u(sb, 2, "int_value", hm3Var.P() ? Long.valueOf(hm3Var.A()) : null);
                            u(sb, 2, "double_value", hm3Var.O() ? Double.valueOf(hm3Var.z()) : null);
                            r(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<cl3> L = yl3Var.L();
                if (L != null) {
                    for (cl3 cl3Var : L) {
                        if (cl3Var != null) {
                            r(sb, 2);
                            sb.append("audience_membership {\n");
                            if (cl3Var.J()) {
                                u(sb, 2, "audience_id", Integer.valueOf(cl3Var.z()));
                            }
                            if (cl3Var.K()) {
                                u(sb, 2, "new_audience", Boolean.valueOf(cl3Var.I()));
                            }
                            t(sb, 2, "current_data", cl3Var.C());
                            if (cl3Var.L()) {
                                t(sb, 2, "previous_data", cl3Var.D());
                            }
                            r(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<hl3> M = yl3Var.M();
                if (M != null) {
                    for (hl3 hl3Var : M) {
                        if (hl3Var != null) {
                            r(sb, 2);
                            sb.append("event {\n");
                            u(sb, 2, "name", this.a.D().d(hl3Var.G()));
                            if (hl3Var.S()) {
                                u(sb, 2, "timestamp_millis", Long.valueOf(hl3Var.C()));
                            }
                            if (hl3Var.R()) {
                                u(sb, 2, "previous_timestamp_millis", Long.valueOf(hl3Var.B()));
                            }
                            if (hl3Var.Q()) {
                                u(sb, 2, "count", Integer.valueOf(hl3Var.z()));
                            }
                            if (hl3Var.A() != 0) {
                                p(sb, 2, hl3Var.H());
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

    final String E(mj3 mj3Var) {
        if (mj3Var == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nevent_filter {\n");
        if (mj3Var.N()) {
            u(sb, 0, "filter_id", Integer.valueOf(mj3Var.A()));
        }
        u(sb, 0, "event_name", this.a.D().d(mj3Var.F()));
        String s = s(mj3Var.J(), mj3Var.K(), mj3Var.L());
        if (!s.isEmpty()) {
            u(sb, 0, "filter_type", s);
        }
        if (mj3Var.M()) {
            v(sb, 1, "event_count_filter", mj3Var.E());
        }
        if (mj3Var.z() > 0) {
            sb.append("  filters {\n");
            Iterator it = mj3Var.G().iterator();
            while (it.hasNext()) {
                q(sb, 2, (oj3) it.next());
            }
        }
        r(sb, 1);
        sb.append("}\n}\n");
        return sb.toString();
    }

    final String F(wj3 wj3Var) {
        if (wj3Var == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nproperty_filter {\n");
        if (wj3Var.I()) {
            u(sb, 0, "filter_id", Integer.valueOf(wj3Var.z()));
        }
        u(sb, 0, "property_name", this.a.D().f(wj3Var.D()));
        String s = s(wj3Var.F(), wj3Var.G(), wj3Var.H());
        if (!s.isEmpty()) {
            u(sb, 0, "filter_type", s);
        }
        q(sb, 1, wj3Var.A());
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
            r7 = 0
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
            r7 = 0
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

    final void J(kl3 kl3Var, Object obj) {
        kw1.l(obj);
        kl3Var.z();
        kl3Var.x();
        kl3Var.w();
        kl3Var.y();
        if (obj instanceof String) {
            kl3Var.D((String) obj);
            return;
        }
        if (obj instanceof Long) {
            kl3Var.B(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            kl3Var.A(((Double) obj).doubleValue());
            return;
        }
        if (!(obj instanceof Bundle[])) {
            this.a.b().r().b("Ignoring invalid (type) event param value", obj);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                kl3 D = ml3.D();
                for (String str : bundle.keySet()) {
                    kl3 D2 = ml3.D();
                    D2.C(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        D2.B(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        D2.D((String) obj2);
                    } else if (obj2 instanceof Double) {
                        D2.A(((Double) obj2).doubleValue());
                    }
                    D.v(D2);
                }
                if (D.t() > 0) {
                    arrayList.add((ml3) D.q());
                }
            }
        }
        kl3Var.u(arrayList);
    }

    final void K(gm3 gm3Var, Object obj) {
        kw1.l(obj);
        gm3Var.v();
        gm3Var.u();
        gm3Var.t();
        if (obj instanceof String) {
            gm3Var.A((String) obj);
            return;
        }
        if (obj instanceof Long) {
            gm3Var.x(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            gm3Var.w(((Double) obj).doubleValue());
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
        kw1.l(bArr);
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
        } catch (y72.a unused) {
            this.a.b().r().a("Failed to load parcelable from buffer");
            return null;
        } finally {
            obtain.recycle();
        }
    }
}
