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
import defpackage.rs2;
import defpackage.ur2;
import java.util.ArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class TransitionSet extends Transition {
    ArrayList Z;
    private boolean a0;
    int b0;
    boolean c0;
    private int d0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends v {
        final /* synthetic */ Transition a;

        a(Transition transition) {
            this.a = transition;
        }

        @Override // androidx.transition.Transition.f
        public void d(Transition transition) {
            this.a.e0();
            transition.a0(this);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class b extends v {
        TransitionSet a;

        b(TransitionSet transitionSet) {
            this.a = transitionSet;
        }

        @Override // androidx.transition.v, androidx.transition.Transition.f
        public void a(Transition transition) {
            TransitionSet transitionSet = this.a;
            if (transitionSet.c0) {
                return;
            }
            transitionSet.m0();
            this.a.c0 = true;
        }

        @Override // androidx.transition.Transition.f
        public void d(Transition transition) {
            TransitionSet transitionSet = this.a;
            int i = transitionSet.b0 - 1;
            transitionSet.b0 = i;
            if (i == 0) {
                transitionSet.c0 = false;
                transitionSet.u();
            }
            transition.a0(this);
        }
    }

    public TransitionSet() {
        this.Z = new ArrayList();
        this.a0 = true;
        this.c0 = false;
        this.d0 = 0;
    }

    private void A0() {
        b bVar = new b(this);
        ArrayList arrayList = this.Z;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Transition) obj).b(bVar);
        }
        this.b0 = this.Z.size();
    }

    private void r0(Transition transition) {
        this.Z.add(transition);
        transition.D = this;
    }

    @Override // androidx.transition.Transition
    public void Y(View view) {
        super.Y(view);
        int size = this.Z.size();
        for (int i = 0; i < size; i++) {
            ((Transition) this.Z.get(i)).Y(view);
        }
    }

    @Override // androidx.transition.Transition
    public void c0(View view) {
        super.c0(view);
        int size = this.Z.size();
        for (int i = 0; i < size; i++) {
            ((Transition) this.Z.get(i)).c0(view);
        }
    }

    @Override // androidx.transition.Transition
    protected void e0() {
        if (this.Z.isEmpty()) {
            m0();
            u();
            return;
        }
        A0();
        int i = 0;
        if (this.a0) {
            ArrayList arrayList = this.Z;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((Transition) obj).e0();
            }
            return;
        }
        for (int i2 = 1; i2 < this.Z.size(); i2++) {
            ((Transition) this.Z.get(i2 - 1)).b(new a((Transition) this.Z.get(i2)));
        }
        Transition transition = (Transition) this.Z.get(0);
        if (transition != null) {
            transition.e0();
        }
    }

    @Override // androidx.transition.Transition
    public void g0(Transition.e eVar) {
        super.g0(eVar);
        this.d0 |= 8;
        int size = this.Z.size();
        for (int i = 0; i < size; i++) {
            ((Transition) this.Z.get(i)).g0(eVar);
        }
    }

    @Override // androidx.transition.Transition
    public void j0(PathMotion pathMotion) {
        super.j0(pathMotion);
        this.d0 |= 4;
        if (this.Z != null) {
            for (int i = 0; i < this.Z.size(); i++) {
                ((Transition) this.Z.get(i)).j0(pathMotion);
            }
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
    public void k0(ur2 ur2Var) {
        super.k0(ur2Var);
        this.d0 |= 2;
        int size = this.Z.size();
        for (int i = 0; i < size; i++) {
            ((Transition) this.Z.get(i)).k0(ur2Var);
        }
    }

    @Override // androidx.transition.Transition
    public void l(y yVar) {
        if (O(yVar.b)) {
            ArrayList arrayList = this.Z;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Transition transition = (Transition) obj;
                if (transition.O(yVar.b)) {
                    transition.l(yVar);
                    yVar.c.add(transition);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    void n(y yVar) {
        super.n(yVar);
        int size = this.Z.size();
        for (int i = 0; i < size; i++) {
            ((Transition) this.Z.get(i)).n(yVar);
        }
    }

    @Override // androidx.transition.Transition
    String n0(String str) {
        String n0 = super.n0(str);
        for (int i = 0; i < this.Z.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(n0);
            sb.append("\n");
            sb.append(((Transition) this.Z.get(i)).n0(str + "  "));
            n0 = sb.toString();
        }
        return n0;
    }

    @Override // androidx.transition.Transition
    public void o(y yVar) {
        if (O(yVar.b)) {
            ArrayList arrayList = this.Z;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Transition transition = (Transition) obj;
                if (transition.O(yVar.b)) {
                    transition.o(yVar);
                    yVar.c.add(transition);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    /* renamed from: o0, reason: merged with bridge method [inline-methods] */
    public TransitionSet b(Transition.f fVar) {
        return (TransitionSet) super.b(fVar);
    }

    @Override // androidx.transition.Transition
    /* renamed from: p0, reason: merged with bridge method [inline-methods] */
    public TransitionSet d(View view) {
        for (int i = 0; i < this.Z.size(); i++) {
            ((Transition) this.Z.get(i)).d(view);
        }
        return (TransitionSet) super.d(view);
    }

    public TransitionSet q0(Transition transition) {
        r0(transition);
        long j = this.o;
        if (j >= 0) {
            transition.f0(j);
        }
        if ((this.d0 & 1) != 0) {
            transition.h0(y());
        }
        if ((this.d0 & 2) != 0) {
            transition.k0(C());
        }
        if ((this.d0 & 4) != 0) {
            transition.j0(B());
        }
        if ((this.d0 & 8) != 0) {
            transition.g0(x());
        }
        return this;
    }

    @Override // androidx.transition.Transition
    /* renamed from: r */
    public Transition clone() {
        TransitionSet transitionSet = (TransitionSet) super.clone();
        transitionSet.Z = new ArrayList();
        int size = this.Z.size();
        for (int i = 0; i < size; i++) {
            transitionSet.r0(((Transition) this.Z.get(i)).clone());
        }
        return transitionSet;
    }

    public Transition s0(int i) {
        if (i < 0 || i >= this.Z.size()) {
            return null;
        }
        return (Transition) this.Z.get(i);
    }

    @Override // androidx.transition.Transition
    void t(ViewGroup viewGroup, z zVar, z zVar2, ArrayList arrayList, ArrayList arrayList2) {
        long F = F();
        int size = this.Z.size();
        for (int i = 0; i < size; i++) {
            Transition transition = (Transition) this.Z.get(i);
            if (F > 0 && (this.a0 || i == 0)) {
                long F2 = transition.F();
                if (F2 > 0) {
                    transition.l0(F2 + F);
                } else {
                    transition.l0(F);
                }
            }
            transition.t(viewGroup, zVar, zVar2, arrayList, arrayList2);
        }
    }

    public int t0() {
        return this.Z.size();
    }

    @Override // androidx.transition.Transition
    /* renamed from: u0, reason: merged with bridge method [inline-methods] */
    public TransitionSet a0(Transition.f fVar) {
        return (TransitionSet) super.a0(fVar);
    }

    @Override // androidx.transition.Transition
    /* renamed from: v0, reason: merged with bridge method [inline-methods] */
    public TransitionSet b0(View view) {
        for (int i = 0; i < this.Z.size(); i++) {
            ((Transition) this.Z.get(i)).b0(view);
        }
        return (TransitionSet) super.b0(view);
    }

    @Override // androidx.transition.Transition
    /* renamed from: w0, reason: merged with bridge method [inline-methods] */
    public TransitionSet f0(long j) {
        ArrayList arrayList;
        super.f0(j);
        if (this.o >= 0 && (arrayList = this.Z) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((Transition) this.Z.get(i)).f0(j);
            }
        }
        return this;
    }

    @Override // androidx.transition.Transition
    /* renamed from: x0, reason: merged with bridge method [inline-methods] */
    public TransitionSet h0(TimeInterpolator timeInterpolator) {
        this.d0 |= 1;
        ArrayList arrayList = this.Z;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((Transition) this.Z.get(i)).h0(timeInterpolator);
            }
        }
        return (TransitionSet) super.h0(timeInterpolator);
    }

    public TransitionSet y0(int i) {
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
    /* renamed from: z0, reason: merged with bridge method [inline-methods] */
    public TransitionSet l0(long j) {
        return (TransitionSet) super.l0(j);
    }

    public TransitionSet(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Z = new ArrayList();
        this.a0 = true;
        this.c0 = false;
        this.d0 = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, o.i);
        y0(rs2.g(obtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionOrdering", 0, 0));
        obtainStyledAttributes.recycle();
    }
}
