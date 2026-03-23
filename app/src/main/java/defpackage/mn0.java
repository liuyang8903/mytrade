package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class mn0 extends g10 {
    public mn0() {
        super(true);
    }

    @Override // defpackage.ml1
    public String b() {
        return "float[]";
    }

    @Override // defpackage.g10
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public float[] k() {
        return new float[0];
    }

    @Override // defpackage.ml1
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public float[] a(Bundle bundle, String str) {
        v11.e(bundle, "bundle");
        v11.e(str, "key");
        Bundle a = l82.a(bundle);
        if (!l82.b(a, str) || l82.w(a, str)) {
            return null;
        }
        return l82.i(a, str);
    }

    @Override // defpackage.ml1
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public float[] l(String str) {
        v11.e(str, "value");
        return new float[]{((Number) ml1.k.l(str)).floatValue()};
    }

    @Override // defpackage.ml1
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public float[] g(String str, float[] fArr) {
        float[] n;
        v11.e(str, "value");
        return (fArr == null || (n = i8.n(fArr, l(str))) == null) ? l(str) : n;
    }

    @Override // defpackage.ml1
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void h(Bundle bundle, String str, float[] fArr) {
        v11.e(bundle, "bundle");
        v11.e(str, "key");
        Bundle a = w82.a(bundle);
        if (fArr != null) {
            w82.f(a, str, fArr);
        } else {
            w82.k(a, str);
        }
    }

    @Override // defpackage.g10
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public List l(float[] fArr) {
        List V;
        if (fArr == null || (V = i8.V(fArr)) == null) {
            return j10.h();
        }
        ArrayList arrayList = new ArrayList(j10.q(V, 10));
        Iterator it = V.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).floatValue()));
        }
        return arrayList;
    }

    @Override // defpackage.ml1
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public boolean j(float[] fArr, float[] fArr2) {
        return i8.d(fArr != null ? i8.u(fArr) : null, fArr2 != null ? i8.u(fArr2) : null);
    }
}
