package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class dc2 extends bc2 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements Iterable, f41 {
        final /* synthetic */ vb2 m;

        public a(vb2 vb2Var) {
            this.m = vb2Var;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.m.iterator();
        }
    }

    public static Iterable g(vb2 vb2Var) {
        v11.e(vb2Var, "<this>");
        return new a(vb2Var);
    }

    public static boolean h(vb2 vb2Var, Object obj) {
        v11.e(vb2Var, "<this>");
        return m(vb2Var, obj) >= 0;
    }

    public static final vb2 i(vb2 vb2Var, lr0 lr0Var) {
        v11.e(vb2Var, "<this>");
        v11.e(lr0Var, "predicate");
        return new gm0(vb2Var, false, lr0Var);
    }

    public static vb2 j(vb2 vb2Var) {
        v11.e(vb2Var, "<this>");
        vb2 i = i(vb2Var, new lr0() { // from class: cc2
            @Override // defpackage.lr0
            public final Object g(Object obj) {
                boolean k;
                k = dc2.k(obj);
                return Boolean.valueOf(k);
            }
        });
        v11.c(i, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(Object obj) {
        return obj == null;
    }

    public static Object l(vb2 vb2Var) {
        v11.e(vb2Var, "<this>");
        Iterator it = vb2Var.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static final int m(vb2 vb2Var, Object obj) {
        v11.e(vb2Var, "<this>");
        int i = 0;
        for (Object obj2 : vb2Var) {
            if (i < 0) {
                j10.p();
            }
            if (v11.a(obj, obj2)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static Object n(vb2 vb2Var) {
        v11.e(vb2Var, "<this>");
        Iterator it = vb2Var.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static vb2 o(vb2 vb2Var, lr0 lr0Var) {
        v11.e(vb2Var, "<this>");
        v11.e(lr0Var, "transform");
        return new sr2(vb2Var, lr0Var);
    }

    public static vb2 p(vb2 vb2Var, lr0 lr0Var) {
        v11.e(vb2Var, "<this>");
        v11.e(lr0Var, "transform");
        return j(new sr2(vb2Var, lr0Var));
    }

    public static vb2 q(vb2 vb2Var, lr0 lr0Var) {
        v11.e(vb2Var, "<this>");
        v11.e(lr0Var, "predicate");
        return new ym2(vb2Var, lr0Var);
    }

    public static List r(vb2 vb2Var) {
        v11.e(vb2Var, "<this>");
        Iterator it = vb2Var.iterator();
        if (!it.hasNext()) {
            return j10.h();
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return j10.d(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
