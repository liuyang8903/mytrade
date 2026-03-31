package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.motion.widget.k;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.d;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class l {
    private final MotionLayout a;
    private HashSet c;
    ArrayList e;
    private ArrayList b = new ArrayList();
    private String d = "ViewTransitionController";
    ArrayList f = new ArrayList();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements d.a {
        final /* synthetic */ k m;
        final /* synthetic */ int n;
        final /* synthetic */ boolean o;
        final /* synthetic */ int p;

        a(k kVar, int i, boolean z, int i2) {
            this.m = kVar;
            this.n = i;
            this.o = z;
            this.p = i2;
        }
    }

    public l(MotionLayout motionLayout) {
        this.a = motionLayout;
    }

    private void f(k kVar, boolean z) {
        ConstraintLayout.getSharedValues().a(kVar.h(), new a(kVar, kVar.h(), z, kVar.g()));
    }

    public void a(k kVar) {
        this.b.add(kVar);
        this.c = null;
        if (kVar.i() == 4) {
            f(kVar, true);
        } else if (kVar.i() == 5) {
            f(kVar, false);
        }
    }

    void b(k.b bVar) {
        if (this.e == null) {
            this.e = new ArrayList();
        }
        this.e.add(bVar);
    }

    void c() {
        ArrayList arrayList = this.e;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((k.b) obj).a();
        }
        this.e.removeAll(this.f);
        this.f.clear();
        if (this.e.isEmpty()) {
            this.e = null;
        }
    }

    boolean d(int i, g gVar) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            k kVar = (k) obj;
            if (kVar.e() == i) {
                kVar.f.a(gVar);
                return true;
            }
        }
        return false;
    }

    void e() {
        this.a.invalidate();
    }

    void g(k.b bVar) {
        this.f.add(bVar);
    }

    void h(MotionEvent motionEvent) {
        l lVar = this;
        int currentState = lVar.a.getCurrentState();
        if (currentState == -1) {
            return;
        }
        if (lVar.c == null) {
            lVar.c = new HashSet();
            ArrayList arrayList = lVar.b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                k kVar = (k) obj;
                int childCount = lVar.a.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = lVar.a.getChildAt(i2);
                    if (kVar.j(childAt)) {
                        childAt.getId();
                        lVar.c.add(childAt);
                    }
                }
            }
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        Rect rect = new Rect();
        int action = motionEvent.getAction();
        ArrayList arrayList2 = lVar.e;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            ArrayList arrayList3 = lVar.e;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                ((k.b) obj2).d(action, x, y);
            }
        }
        if (action == 0 || action == 1) {
            androidx.constraintlayout.widget.c p0 = lVar.a.p0(currentState);
            ArrayList arrayList4 = lVar.b;
            int size3 = arrayList4.size();
            int i4 = 0;
            while (i4 < size3) {
                int i5 = i4 + 1;
                k kVar2 = (k) arrayList4.get(i4);
                if (kVar2.l(action)) {
                    Iterator it = lVar.c.iterator();
                    while (it.hasNext()) {
                        View view = (View) it.next();
                        if (kVar2.j(view)) {
                            view.getHitRect(rect);
                            if (rect.contains((int) x, (int) y)) {
                                kVar2.c(lVar, lVar.a, currentState, p0, view);
                            }
                            lVar = this;
                        }
                    }
                }
                lVar = this;
                i4 = i5;
            }
        }
    }
}
