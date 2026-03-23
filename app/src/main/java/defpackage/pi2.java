package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class pi2 extends g10 {
    public pi2() {
        super(true);
    }

    @Override // defpackage.ml1
    public String b() {
        return "string[]";
    }

    @Override // defpackage.g10
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public String[] k() {
        return new String[0];
    }

    @Override // defpackage.ml1
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public String[] a(Bundle bundle, String str) {
        v11.e(bundle, "bundle");
        v11.e(str, "key");
        Bundle a = l82.a(bundle);
        if (!l82.b(a, str) || l82.w(a, str)) {
            return null;
        }
        return l82.s(a, str);
    }

    @Override // defpackage.ml1
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public String[] l(String str) {
        v11.e(str, "value");
        return new String[]{str};
    }

    @Override // defpackage.ml1
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public String[] g(String str, String[] strArr) {
        String[] strArr2;
        v11.e(str, "value");
        return (strArr == null || (strArr2 = (String[]) i8.q(strArr, l(str))) == null) ? l(str) : strArr2;
    }

    @Override // defpackage.ml1
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public void h(Bundle bundle, String str, String[] strArr) {
        v11.e(bundle, "bundle");
        v11.e(str, "key");
        Bundle a = w82.a(bundle);
        if (strArr != null) {
            w82.q(a, str, strArr);
        } else {
            w82.k(a, str);
        }
    }

    @Override // defpackage.g10
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public List l(String[] strArr) {
        if (strArr == null) {
            return j10.h();
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(pl1.c(pl1.a, str, null, 2, null));
        }
        return arrayList;
    }

    @Override // defpackage.ml1
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public boolean j(String[] strArr, String[] strArr2) {
        return i8.d(strArr, strArr2);
    }
}
