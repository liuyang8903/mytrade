package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class mj2 {
    public static Bundle a(Bundle bundle) {
        k61.e(bundle, "source");
        return bundle;
    }

    public static final void b(Bundle bundle, Bundle bundle2) {
        k61.e(bundle2, "from");
        bundle.putAll(bundle2);
    }

    public static final void c(Bundle bundle, String str, boolean z) {
        k61.e(str, "key");
        bundle.putBoolean(str, z);
    }

    public static final void d(Bundle bundle, String str, boolean[] zArr) {
        k61.e(str, "key");
        k61.e(zArr, "value");
        bundle.putBooleanArray(str, zArr);
    }

    public static final void e(Bundle bundle, String str, float f) {
        k61.e(str, "key");
        bundle.putFloat(str, f);
    }

    public static final void f(Bundle bundle, String str, float[] fArr) {
        k61.e(str, "key");
        k61.e(fArr, "value");
        bundle.putFloatArray(str, fArr);
    }

    public static final void g(Bundle bundle, String str, int i) {
        k61.e(str, "key");
        bundle.putInt(str, i);
    }

    public static final void h(Bundle bundle, String str, int[] iArr) {
        k61.e(str, "key");
        k61.e(iArr, "value");
        bundle.putIntArray(str, iArr);
    }

    public static final void i(Bundle bundle, String str, long j) {
        k61.e(str, "key");
        bundle.putLong(str, j);
    }

    public static final void j(Bundle bundle, String str, long[] jArr) {
        k61.e(str, "key");
        k61.e(jArr, "value");
        bundle.putLongArray(str, jArr);
    }

    public static final void k(Bundle bundle, String str) {
        k61.e(str, "key");
        bundle.putString(str, null);
    }

    public static final void l(Bundle bundle, String str, Parcelable parcelable) {
        k61.e(str, "key");
        k61.e(parcelable, "value");
        bundle.putParcelable(str, parcelable);
    }

    public static final void m(Bundle bundle, String str, List list) {
        k61.e(str, "key");
        k61.e(list, "value");
        bundle.putParcelableArrayList(str, nj2.a(list));
    }

    public static final void n(Bundle bundle, String str, Bundle bundle2) {
        k61.e(str, "key");
        k61.e(bundle2, "value");
        bundle.putBundle(str, bundle2);
    }

    public static final void o(Bundle bundle, String str, List list) {
        k61.e(str, "key");
        k61.e(list, "value");
        m(bundle, str, list);
    }

    public static final void p(Bundle bundle, String str, String str2) {
        k61.e(str, "key");
        k61.e(str2, "value");
        bundle.putString(str, str2);
    }

    public static final void q(Bundle bundle, String str, String[] strArr) {
        k61.e(str, "key");
        k61.e(strArr, "value");
        bundle.putStringArray(str, strArr);
    }

    public static final void r(Bundle bundle, String str, List list) {
        k61.e(str, "key");
        k61.e(list, "value");
        bundle.putStringArrayList(str, nj2.a(list));
    }

    public static final void s(Bundle bundle, String str) {
        k61.e(str, "key");
        bundle.remove(str);
    }
}
