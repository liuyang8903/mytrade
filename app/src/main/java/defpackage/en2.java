package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class en2 extends cn2 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements Iterable, b91 {
        final /* synthetic */ um2 m;

        public a(um2 um2Var) {
            this.m = um2Var;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.m.iterator();
        }
    }

    public static Iterable i(um2 um2Var) {
        k61.e(um2Var, "<this>");
        return new a(um2Var);
    }

    public static boolean j(um2 um2Var, Object obj) {
        k61.e(um2Var, "<this>");
        return o(um2Var, obj) >= 0;
    }

    public static final um2 k(um2 um2Var, nv0 nv0Var) {
        k61.e(um2Var, "<this>");
        k61.e(nv0Var, "predicate");
        return new pp0(um2Var, false, nv0Var);
    }

    public static um2 l(um2 um2Var) {
        k61.e(um2Var, "<this>");
        um2 k = k(um2Var, new nv0() { // from class: dn2
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                boolean m;
                m = en2.m(obj);
                return Boolean.valueOf(m);
            }
        });
        k61.c(k, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(Object obj) {
        return obj == null;
    }

    public static Object n(um2 um2Var) {
        k61.e(um2Var, "<this>");
        Iterator it = um2Var.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static final int o(um2 um2Var, Object obj) {
        k61.e(um2Var, "<this>");
        int i = 0;
        for (Object obj2 : um2Var) {
            if (i < 0) {
                j20.s();
            }
            if (k61.a(obj, obj2)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final Appendable p(um2 um2Var, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, nv0 nv0Var) {
        k61.e(um2Var, "<this>");
        k61.e(appendable, "buffer");
        k61.e(charSequence, "separator");
        k61.e(charSequence2, "prefix");
        k61.e(charSequence3, "postfix");
        k61.e(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i2 = 0;
        for (Object obj : um2Var) {
            i2++;
            if (i2 > 1) {
                appendable.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            vu2.a(appendable, obj, nv0Var);
        }
        if (i >= 0 && i2 > i) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    public static final String q(um2 um2Var, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, nv0 nv0Var) {
        k61.e(um2Var, "<this>");
        k61.e(charSequence, "separator");
        k61.e(charSequence2, "prefix");
        k61.e(charSequence3, "postfix");
        k61.e(charSequence4, "truncated");
        return ((StringBuilder) p(um2Var, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, nv0Var)).toString();
    }

    public static /* synthetic */ String r(um2 um2Var, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, nv0 nv0Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i2 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i2 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i2 & 8) != 0) {
            i = -1;
        }
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i2 & 32) != 0) {
            nv0Var = null;
        }
        CharSequence charSequence5 = charSequence4;
        nv0 nv0Var2 = nv0Var;
        return q(um2Var, charSequence, charSequence2, charSequence3, i, charSequence5, nv0Var2);
    }

    public static Object s(um2 um2Var) {
        k61.e(um2Var, "<this>");
        Iterator it = um2Var.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static um2 t(um2 um2Var, nv0 nv0Var) {
        k61.e(um2Var, "<this>");
        k61.e(nv0Var, "transform");
        return new j43(um2Var, nv0Var);
    }

    public static um2 u(um2 um2Var, nv0 nv0Var) {
        k61.e(um2Var, "<this>");
        k61.e(nv0Var, "transform");
        return l(new j43(um2Var, nv0Var));
    }

    public static um2 v(um2 um2Var, nv0 nv0Var) {
        k61.e(um2Var, "<this>");
        k61.e(nv0Var, "predicate");
        return new dz2(um2Var, nv0Var);
    }

    public static List w(um2 um2Var) {
        k61.e(um2Var, "<this>");
        Iterator it = um2Var.iterator();
        if (!it.hasNext()) {
            return j20.j();
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return j20.d(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
