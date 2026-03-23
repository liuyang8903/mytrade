package defpackage;

import android.view.View;
import androidx.transition.y;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class oz2 extends ur2 {
    private static final String[] a = {"android:visibilityPropagation:visibility", "android:visibilityPropagation:center"};

    private static int d(y yVar, int i) {
        int[] iArr;
        if (yVar == null || (iArr = (int[]) yVar.a.get("android:visibilityPropagation:center")) == null) {
            return -1;
        }
        return iArr[i];
    }

    @Override // defpackage.ur2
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

    @Override // defpackage.ur2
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
