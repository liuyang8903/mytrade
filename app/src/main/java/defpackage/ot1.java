package defpackage;

import android.net.NetworkRequest;
import android.os.Build;
import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ot1 {
    private static final int[] a = {13, 15, 14};

    public static final int[] b(NetworkRequest networkRequest) {
        k61.e(networkRequest, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            return mt1.a.a(networkRequest);
        }
        int[] iArr = {17, 5, 2, 10, 29, 19, 3, 32, 7, 4, 12, 36, 23, 0, 33, 20, 11, 13, 18, 21, 15, 35, 34, 8, 1, 25, 14, 16, 6, 9};
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 30; i++) {
            int i2 = iArr[i];
            if (jt1.a.c(networkRequest, i2)) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        return j20.u0(arrayList);
    }

    public static final int[] c(NetworkRequest networkRequest) {
        k61.e(networkRequest, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            return mt1.a.b(networkRequest);
        }
        int[] iArr = {2, 0, 3, 6, 10, 9, 8, 4, 1, 5};
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 10; i++) {
            int i2 = iArr[i];
            if (jt1.a.d(networkRequest, i2)) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        return j20.u0(arrayList);
    }
}
