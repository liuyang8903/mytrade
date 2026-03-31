package androidx.transition;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Transition;
import defpackage.k53;
import defpackage.l43;
import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class TransitionSet extends Transition {
    ArrayList Z;
    private boolean a0;
    int b0;
    boolean c0;
    private int d0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends v {
        final /* synthetic */ Transition a;

        a(Transition transition) {
            this.a = transition;
        }

        @Override // androidx.transition.Transition.g
        public void d(Transition transition) {
            this.a.j0();
            transition.f0(this);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class b extends v {
        TransitionSet a;

        b(TransitionSet transitionSet) {
            this.a = transitionSet;
        }

        @Override // androidx.transition.v, androidx.transition.Transition.g
        public void a(Transition transition) {
            TransitionSet transitionSet = this.a;
            if (transitionSet.c0) {
                return;
            }
            transitionSet.r0();
            this.a.c0 = true;
        }

        @Override // androidx.transition.Transition.g
        public void d(Transition transition) {
            TransitionSet transitionSet = this.a;
            int i = transitionSet.b0 - 1;
            transitionSet.b0 = i;
            if (i == 0) {
                transitionSet.c0 = false;
                transitionSet.v();
            }
            transition.f0(this);
        }
    }

    public TransitionSet() {
        this.Z = new ArrayList();
        this.a0 = true;
        this.c0 = false;
        this.d0 = 0;
    }

    private void F0() {
        b bVar = new b(this);
        ArrayList arrayList = this.Z;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Transition) obj).a(bVar);
        }
        this.b0 = this.Z.size();
    }

    private void w0(Transition transition) {
        this.Z.add(transition);
        transition.D = this;
    }

    @Override // androidx.transition.Transition
    /* renamed from: A0, reason: merged with bridge method [inline-methods] */
    public TransitionSet g0(View view) {
        for (int i = 0; i < this.Z.size(); i++) {
            ((Transition) this.Z.get(i)).g0(view);
        }
        return (TransitionSet) super.g0(view);
    }

    @Override // androidx.transition.Transition
    /* renamed from: B0, reason: merged with bridge method [inline-methods] */
    public TransitionSet k0(long j) {
        ArrayList arrayList;
        super.k0(j);
        if (this.o >= 0 && (arrayList = this.Z) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((Transition) this.Z.get(i)).k0(j);
            }
        }
        return this;
    }

    @Override // androidx.transition.Transition
    /* renamed from: C0, reason: merged with bridge method [inline-methods] */
    public TransitionSet m0(TimeInterpolator timeInterpolator) {
        this.d0 |= 1;
        ArrayList arrayList = this.Z;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((Transition) this.Z.get(i)).m0(timeInterpolator);
            }
        }
        return (TransitionSet) super.m0(timeInterpolator);
    }

    public TransitionSet D0(int i) {
        if (i == 0) {
            this.a0 = true;
            return this;
        }
        if (i == 1) {
            this.a0 = false;
            return this;
        }
        throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i);
    }

    @Override // androidx.transition.Transition
    /* renamed from: E0, reason: merged with bridge method [inline-methods] */
    public TransitionSet q0(long j) {
        return (TransitionSet) super.q0(j);
    }

    @Override // androidx.transition.Transition
    public void d0(View view) {
        super.d0(view);
        int size = this.Z.size();
        for (int i = 0; i < size; i++) {
            ((Transition) this.Z.get(i)).d0(view);
        }
    }

    @Override // androidx.transition.Transition
    public void h0(View view) {
        super.h0(view);
        int size = this.Z.size();
        for (int i = 0; i < size; i++) {
            ((Transition) this.Z.get(i)).h0(view);
        }
    }

    @Override // androidx.transition.Transition
    protected void j0() {
        if (this.Z.isEmpty()) {
            r0();
            v();
            return;
        }
        F0();
        int i = 0;
        if (this.a0) {
            ArrayList arrayList = this.Z;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((Transition) obj).j0();
            }
            return;
        }
        for (int i2 = 1; i2 < this.Z.size(); i2++) {
            ((Transition) this.Z.get(i2 - 1)).a(new a((Transition) this.Z.get(i2)));
        }
        Transition transition = (Transition) this.Z.get(0);
        if (transition != null) {
            transition.j0();
        }
    }

    @Override // androidx.transition.Transition
    protected void k() {
        super.k();
        int size = this.Z.size();
        for (int i = 0; i < size; i++) {
            ((Transition) this.Z.get(i)).k();
        }
    }

    @Override // androidx.transition.Transition
    public void l0(Transition.f fVar) {
        super.l0(fVar);
        this.d0 |= 8;
        int size = this.Z.size();
        for (int i = 0; i < size; i++) {
            ((Transition) this.Z.get(i)).l0(fVar);
        }
    }

    @Override // androidx.transition.Transition
    public void m(y yVar) {
        if (T(yVar.b)) {
            ArrayList arrayList = this.Z;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Transition transition = (Transition) obj;
                if (transition.T(yVar.b)) {
                    transition.m(yVar);
                    yVar.c.add(transition);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    void o(y yVar) {
        super.o(yVar);
        int size = this.Z.size();
        for (int i = 0; i < size; i++) {
            ((Transition) this.Z.get(i)).o(yVar);
        }
    }

    @Override // androidx.transition.Transition
    public void o0(PathMotion pathMotion) {
        super.o0(pathMotion);
        this.d0 |= 4;
        if (this.Z != null) {
            for (int i = 0; i < this.Z.size(); i++) {
                ((Transition) this.Z.get(i)).o0(pathMotion);
            }
        }
    }

    @Override // androidx.transition.Transition
    public void p(y yVar) {
        if (T(yVar.b)) {
            ArrayList arrayList = this.Z;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Transition transition = (Transition) obj;
                if (transition.T(yVar.b)) {
                    transition.p(yVar);
                    yVar.c.add(transition);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    public void p0(l43 l43Var) {
        super.p0(l43Var);
        this.d0 |= 2;
        int size = this.Z.size();
        for (int i = 0; i < size; i++) {
            ((Transition) this.Z.get(i)).p0(l43Var);
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: s */
    public Transition clone() {
        TransitionSet transitionSet = (TransitionSet) super.clone();
        transitionSet.Z = new ArrayList();
        int size = this.Z.size();
        for (int i = 0; i < size; i++) {
            transitionSet.w0(((Transition) this.Z.get(i)).clone());
        }
        return transitionSet;
    }

    @Override // androidx.transition.Transition
    String s0(String str) {
        String s0 = super.s0(str);
        for (int i = 0; i < this.Z.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(s0);
            sb.append("\n");
            sb.append(((Transition) this.Z.get(i)).s0(str + "  "));
            s0 = sb.toString();
        }
        return s0;
    }

    @Override // androidx.transition.Transition
    /* renamed from: t0, reason: merged with bridge method [inline-methods] */
    public TransitionSet a(Transition.g gVar) {
        return (TransitionSet) super.a(gVar);
    }

    @Override // androidx.transition.Transition
    void u(ViewGroup viewGroup, z zVar, z zVar2, ArrayList arrayList, ArrayList arrayList2) {
        long K = K();
        int size = this.Z.size();
        for (int i = 0; i < size; i++) {
            Transition transition = (Transition) this.Z.get(i);
            if (K > 0 && (this.a0 || i == 0)) {
                long K2 = transition.K();
                if (K2 > 0) {
                    transition.q0(K2 + K);
                } else {
                    transition.q0(K);
                }
            }
            transition.u(viewGroup, zVar, zVar2, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: u0, reason: merged with bridge method [inline-methods] */
    public TransitionSet d(View view) {
        for (int i = 0; i < this.Z.size(); i++) {
            ((Transition) this.Z.get(i)).d(view);
        }
        return (TransitionSet) super.d(view);
    }

    public TransitionSet v0(Transition transition) {
        w0(transition);
        long j = this.o;
        if (j >= 0) {
            transition.k0(j);
        }
        if ((this.d0 & 1) != 0) {
            transition.m0(D());
        }
        if ((this.d0 & 2) != 0) {
            transition.p0(H());
        }
        if ((this.d0 & 4) != 0) {
            transition.o0(G());
        }
        if ((this.d0 & 8) != 0) {
            transition.l0(C());
        }
        return this;
    }

    @Override // androidx.transition.Transition
    public Transition w(View view, boolean z) {
        for (int i = 0; i < this.Z.size(); i++) {
            ((Transition) this.Z.get(i)).w(view, z);
        }
        return super.w(view, z);
    }

    @Override // androidx.transition.Transition
    public Transition x(Class cls, boolean z) {
        for (int i = 0; i < this.Z.size(); i++) {
            ((Transition) this.Z.get(i)).x(cls, z);
        }
        return super.x(cls, z);
    }

    public Transition x0(int i) {
        if (i < 0 || i >= this.Z.size()) {
            return null;
        }
        return (Transition) this.Z.get(i);
    }

    public int y0() {
        return this.Z.size();
    }

    @Override // androidx.transition.Transition
    /* renamed from: z0, reason: merged with bridge method [inline-methods] */
    public TransitionSet f0(Transition.g gVar) {
        return (TransitionSet) super.f0(gVar);
    }

    public TransitionSet(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Z = new ArrayList();
        this.a0 = true;
        this.c0 = false;
        this.d0 = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, o.i);
        D0(k53.g(obtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionOrdering", 0, 0));
        obtainStyledAttributes.recycle();
    }
}
