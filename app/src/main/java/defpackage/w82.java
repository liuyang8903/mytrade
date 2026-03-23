package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class w82 {
    public static Bundle a(Bundle bundle) {
        v11.e(bundle, "source");
        return bundle;
    }

    public static final void b(Bundle bundle, Bundle bundle2) {
        v11.e(bundle2, "from");
        bundle.putAll(bundle2);
    }

    public static final void c(Bundle bundle, String str, boolean z) {
        v11.e(str, "key");
        bundle.putBoolean(str, z);
    }

    public static final void d(Bundle bundle, String str, boolean[] zArr) {
        v11.e(str, "key");
        v11.e(zArr, "value");
        bundle.putBooleanArray(str, zArr);
    }

    public static final void e(Bundle bundle, String str, float f) {
        v11.e(str, "key");
        bundle.putFloat(str, f);
    }

    public static final void f(Bundle bundle, String str, float[] fArr) {
        v11.e(str, "key");
        v11.e(fArr, "value");
        bundle.putFloatArray(str, fArr);
    }

    public static final void g(Bundle bundle, String str, int i) {
        v11.e(str, "key");
        bundle.putInt(str, i);
    }

    public static final void h(Bundle bundle, String str, int[] iArr) {
        v11.e(str, "key");
        v11.e(iArr, "value");
        bundle.putIntArray(str, iArr);
    }

    public static final void i(Bundle bundle, String str, long j) {
        v11.e(str, "key");
        bundle.putLong(str, j);
    }

    public static final void j(Bundle bundle, String str, long[] jArr) {
        v11.e(str, "key");
        v11.e(jArr, "value");
        bundle.putLongArray(str, jArr);
    }

    public static final void k(Bundle bundle, String str) {
        v11.e(str, "key");
        bundle.putString(str, null);
    }

    public static final void l(Bundle bundle, String str, Parcelable parcelable) {
        v11.e(str, "key");
        v11.e(parcelable, "value");
        bundle.putParcelable(str, parcelable);
    }

    public static final void m(Bundle bundle, String str, List list) {
        v11.e(str, "key");
        v11.e(list, "value");
        bundle.putParcelableArrayList(str, x82.a(list));
    }

    public static final void n(Bundle bundle, String str, Bundle bundle2) {
        v11.e(str, "key");
        v11.e(bundle2, "value");
        bundle.putBundle(str, bundle2);
    }

    public static final void o(Bundle bundle, String str, List list) {
        v11.e(str, "key");
        v11.e(list, "value");
        m(bundle, str, list);
    }

    public static final void p(Bundle bundle, String str, String str2) {
        v11.e(str, "key");
        v11.e(str2, "value");
        bundle.putString(str, str2);
    }

    public static final void q(Bundle bundle, String str, String[] strArr) {
        v11.e(str, "key");
        v11.e(strArr, "value");
        bundle.putStringArray(str, strArr);
    }

    public static final void r(Bundle bundle, String str, List list) {
        v11.e(str, "key");
        v11.e(list, "value");
        bundle.putStringArrayList(str, x82.a(list));
    }

    public static final void s(Bundle bundle, String str) {
        v11.e(str, "key");
        bundle.remove(str);
    }
}
