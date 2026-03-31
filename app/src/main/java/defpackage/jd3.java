package defpackage;

import android.view.View;
import androidx.transition.y;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class jd3 extends l43 {
    private static final String[] a = {"android:visibilityPropagation:visibility", "android:visibilityPropagation:center"};

    private static int d(y yVar, int i) {
        int[] iArr;
        if (yVar == null || (iArr = (int[]) yVar.a.get("android:visibilityPropagation:center")) == null) {
            return -1;
        }
        return iArr[i];
    }

    @Override // defpackage.l43
    public void a(y yVar) {
        View view = yVar.b;
        Integer num = (Integer) yVar.a.get("android:visibility:visibility");
        if (num == null) {
            num = Integer.valueOf(view.getVisibility());
        }
        yVar.a.put("android:visibilityPropagation:visibility", num);
        int[] iArr = {r4, 0};
        view.getLocationOnScreen(iArr);
        int round = iArr[0] + Math.round(view.getTranslationX());
        iArr[0] = round + (view.getWidth() / 2);
        int round2 = iArr[1] + Math.round(view.getTranslationY());
        iArr[1] = round2;
        iArr[1] = round2 + (view.getHeight() / 2);
        yVar.a.put("android:visibilityPropagation:center", iArr);
    }

    @Override // defpackage.l43
    public String[] b() {
        return a;
    }

    public int e(y yVar) {
        Integer num;
        if (yVar == null || (num = (Integer) yVar.a.get("android:visibilityPropagation:visibility")) == null) {
            return 8;
        }
        return num.intValue();
    }

    public int f(y yVar) {
        return d(yVar, 0);
    }

    public int g(y yVar) {
        return d(yVar, 1);
    }
}
