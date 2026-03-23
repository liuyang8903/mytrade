package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import defpackage.po0;
import defpackage.vu0;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class dl0 {
    public static final dl0 a = new dl0();

    private dl0() {
    }

    private final boolean c(Activity activity, hg hgVar) {
        Rect a2 = i23.a.a(activity).a();
        if (hgVar.e()) {
            return false;
        }
        if (hgVar.d() != a2.width() && hgVar.a() != a2.height()) {
            return false;
        }
        if (hgVar.d() >= a2.width() || hgVar.a() >= a2.height()) {
            return (hgVar.d() == a2.width() && hgVar.a() == a2.height()) ? false : true;
        }
        return false;
    }

    public final po0 a(Activity activity, FoldingFeature foldingFeature) {
        vu0.b a2;
        po0.b bVar;
        v11.e(activity, "activity");
        v11.e(foldingFeature, "oemFeature");
        int type = foldingFeature.getType();
        if (type == 1) {
            a2 = vu0.b.b.a();
        } else {
            if (type != 2) {
                return null;
            }
            a2 = vu0.b.b.b();
        }
        int state = foldingFeature.getState();
        if (state == 1) {
            bVar = po0.b.c;
        } else {
            if (state != 2) {
                return null;
            }
            bVar = po0.b.d;
        }
        Rect bounds = foldingFeature.getBounds();
        v11.d(bounds, "oemFeature.bounds");
        if (!c(activity, new hg(bounds))) {
            return null;
        }
        Rect bounds2 = foldingFeature.getBounds();
        v11.d(bounds2, "oemFeature.bounds");
        return new vu0(new hg(bounds2), a2, bVar);
    }

    public final d23 b(Activity activity, WindowLayoutInfo windowLayoutInfo) {
        po0 po0Var;
        v11.e(activity, "activity");
        v11.e(windowLayoutInfo, "info");
        List<FoldingFeature> displayFeatures = windowLayoutInfo.getDisplayFeatures();
        v11.d(displayFeatures, "info.displayFeatures");
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature foldingFeature : displayFeatures) {
            if (foldingFeature instanceof FoldingFeature) {
                dl0 dl0Var = a;
                v11.d(foldingFeature, "feature");
                po0Var = dl0Var.a(activity, foldingFeature);
            } else {
                po0Var = null;
            }
            if (po0Var != null) {
                arrayList.add(po0Var);
            }
        }
        return new d23(arrayList);
    }
}
