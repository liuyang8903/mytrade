package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class lf extends g10 {
    public lf() {
        super(true);
    }

    @Override // defpackage.ml1
    public String b() {
        return "boolean[]";
    }

    @Override // defpackage.g10
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public boolean[] k() {
        return new boolean[0];
    }

    @Override // defpackage.ml1
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public boolean[] a(Bundle bundle, String str) {
        v11.e(bundle, "bundle");
        v11.e(str, "key");
        Bundle a = l82.a(bundle);
        if (!l82.b(a, str) || l82.w(a, str)) {
            return null;
        }
        return l82.f(a, str);
    }

    @Override // defpackage.ml1
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public boolean[] l(String str) {
        v11.e(str, "value");
        return new boolean[]{((Boolean) ml1.n.l(str)).booleanValue()};
    }

    @Override // defpackage.ml1
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public boolean[] g(String str, boolean[] zArr) {
        boolean[] r;
        v11.e(str, "value");
        return (zArr == null || (r = i8.r(zArr, l(str))) == null) ? l(str) : r;
    }

    @Override // defpackage.ml1
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void h(Bundle bundle, String str, boolean[] zArr) {
        v11.e(bundle, "bundle");
        v11.e(str, "key");
        Bundle a = w82.a(bundle);
        if (zArr != null) {
            w82.d(a, str, zArr);
        } else {
            w82.k(a, str);
        }
    }

    @Override // defpackage.g10
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public List l(boolean[] zArr) {
        List Z;
        if (zArr == null || (Z = i8.Z(zArr)) == null) {
            return j10.h();
        }
        ArrayList arrayList = new ArrayList(j10.q(Z, 10));
        Iterator it = Z.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Boolean) it.next()).booleanValue()));
        }
        return arrayList;
    }

    @Override // defpackage.ml1
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public boolean j(boolean[] zArr, boolean[] zArr2) {
        return i8.d(zArr != null ? i8.t(zArr) : null, zArr2 != null ? i8.t(zArr2) : null);
    }
}
