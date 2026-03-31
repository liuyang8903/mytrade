package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import defpackage.cz0;
import defpackage.ks0;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class xn0 {
    public static final xn0 a = new xn0();

    private xn0() {
    }

    private final boolean c(Activity activity, pg pgVar) {
        Rect a2 = mg3.a.a(activity).a();
        if (pgVar.e()) {
            return false;
        }
        if (pgVar.d() != a2.width() && pgVar.a() != a2.height()) {
            return false;
        }
        if (pgVar.d() >= a2.width() || pgVar.a() >= a2.height()) {
            return (pgVar.d() == a2.width() && pgVar.a() == a2.height()) ? false : true;
        }
        return false;
    }

    public final ks0 a(Activity activity, FoldingFeature foldingFeature) {
        cz0.b a2;
        ks0.b bVar;
        k61.e(activity, "activity");
        k61.e(foldingFeature, "oemFeature");
        int type = foldingFeature.getType();
        if (type == 1) {
            a2 = cz0.b.b.a();
        } else {
            if (type != 2) {
                return null;
            }
            a2 = cz0.b.b.b();
        }
        int state = foldingFeature.getState();
        if (state == 1) {
            bVar = ks0.b.c;
        } else {
            if (state != 2) {
                return null;
            }
            bVar = ks0.b.d;
        }
        Rect bounds = foldingFeature.getBounds();
        k61.d(bounds, "oemFeature.bounds");
        if (!c(activity, new pg(bounds))) {
            return null;
        }
        Rect bounds2 = foldingFeature.getBounds();
        k61.d(bounds2, "oemFeature.bounds");
        return new cz0(new pg(bounds2), a2, bVar);
    }

    public final hg3 b(Activity activity, WindowLayoutInfo windowLayoutInfo) {
        ks0 ks0Var;
        k61.e(activity, "activity");
        k61.e(windowLayoutInfo, "info");
        List<FoldingFeature> displayFeatures = windowLayoutInfo.getDisplayFeatures();
        k61.d(displayFeatures, "info.displayFeatures");
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature foldingFeature : displayFeatures) {
            if (foldingFeature instanceof FoldingFeature) {
                xn0 xn0Var = a;
                k61.d(foldingFeature, "feature");
                ks0Var = xn0Var.a(activity, foldingFeature);
            } else {
                ks0Var = null;
            }
            if (ks0Var != null) {
                arrayList.add(ks0Var);
            }
        }
        return new hg3(arrayList);
    }
}
