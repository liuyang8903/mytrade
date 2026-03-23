package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class bc3 implements Iterable, nd3, cd3 {
    final SortedMap m;
    final Map n;

    public bc3() {
        this.m = new TreeMap();
        this.n = new TreeMap();
    }

    public final void A(int i, nd3 nd3Var) {
        if (i > 32468) {
            throw new IllegalStateException("Array too large");
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException("Out of bounds index: " + i);
        }
        if (nd3Var == null) {
            this.m.remove(Integer.valueOf(i));
        } else {
            this.m.put(Integer.valueOf(i), nd3Var);
        }
    }

    public final boolean B(int i) {
        if (i >= 0 && i <= ((Integer) this.m.lastKey()).intValue()) {
            return this.m.containsKey(Integer.valueOf(i));
        }
        throw new IndexOutOfBoundsException("Out of bounds index: " + i);
    }

    @Override // defpackage.nd3
    public final nd3 d() {
        bc3 bc3Var = new bc3();
        for (Map.Entry entry : this.m.entrySet()) {
            if (entry.getValue() instanceof cd3) {
                bc3Var.m.put((Integer) entry.getKey(), (nd3) entry.getValue());
            } else {
                bc3Var.m.put((Integer) entry.getKey(), ((nd3) entry.getValue()).d());
            }
        }
        return bc3Var;
    }

    @Override // defpackage.nd3
    public final Double e() {
        return this.m.size() == 1 ? s(0).e() : this.m.size() <= 0 ? Double.valueOf(0.0d) : Double.valueOf(Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bc3)) {
            return false;
        }
        bc3 bc3Var = (bc3) obj;
        if (r() != bc3Var.r()) {
            return false;
        }
        if (this.m.isEmpty()) {
            return bc3Var.m.isEmpty();
        }
        for (int intValue = ((Integer) this.m.firstKey()).intValue(); intValue <= ((Integer) this.m.lastKey()).intValue(); intValue++) {
            if (!s(intValue).equals(bc3Var.s(intValue))) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.nd3
    public final String f() {
        return t(",");
    }

    @Override // defpackage.nd3
    public final Boolean h() {
        return Boolean.TRUE;
    }

    public final int hashCode() {
        return this.m.hashCode() * 31;
    }

    @Override // defpackage.nd3
    public final Iterator i() {
        return new tb3(this, this.m.keySet().iterator(), this.n.keySet().iterator());
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new wb3(this);
    }

    @Override // defpackage.nd3
    public final nd3 k(String str, rl3 rl3Var, List list) {
        return ("concat".equals(str) || "every".equals(str) || "filter".equals(str) || "forEach".equals(str) || "indexOf".equals(str) || "join".equals(str) || "lastIndexOf".equals(str) || "map".equals(str) || "pop".equals(str) || "push".equals(str) || "reduce".equals(str) || "reduceRight".equals(str) || "reverse".equals(str) || "shift".equals(str) || "slice".equals(str) || "some".equals(str) || "sort".equals(str) || "splice".equals(str) || "toString".equals(str) || "unshift".equals(str)) ? cf3.a(str, this, rl3Var, list) : xc3.a(this, new wd3(str), rl3Var, list);
    }

    @Override // defpackage.cd3
    public final boolean l(String str) {
        return "length".equals(str) || this.n.containsKey(str);
    }

    @Override // defpackage.cd3
    public final void m(String str, nd3 nd3Var) {
        if (nd3Var == null) {
            this.n.remove(str);
        } else {
            this.n.put(str, nd3Var);
        }
    }

    @Override // defpackage.cd3
    public final nd3 o(String str) {
        nd3 nd3Var;
        return "length".equals(str) ? new oc3(Double.valueOf(r())) : (!l(str) || (nd3Var = (nd3) this.n.get(str)) == null) ? nd3.e : nd3Var;
    }

    public final int p() {
        return this.m.size();
    }

    public final int r() {
        if (this.m.isEmpty()) {
            return 0;
        }
        return ((Integer) this.m.lastKey()).intValue() + 1;
    }

    public final nd3 s(int i) {
        nd3 nd3Var;
        if (i < r()) {
            return (!B(i) || (nd3Var = (nd3) this.m.get(Integer.valueOf(i))) == null) ? nd3.e : nd3Var;
        }
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    public final String t(String str) {
        if (str == null) {
            str = "";
        }
        StringBuilder sb = new StringBuilder();
        if (!this.m.isEmpty()) {
            for (int i = 0; i < r(); i++) {
                nd3 s = s(i);
                sb.append(str);
                if (!(s instanceof yd3) && !(s instanceof id3)) {
                    sb.append(s.f());
                }
            }
            sb.delete(0, str.length());
        }
        return sb.toString();
    }

    public final String toString() {
        return t(",");
    }

    public final Iterator u() {
        return this.m.keySet().iterator();
    }

    public final List v() {
        ArrayList arrayList = new ArrayList(r());
        for (int i = 0; i < r(); i++) {
            arrayList.add(s(i));
        }
        return arrayList;
    }

    public final void w() {
        this.m.clear();
    }

    public final void y(int i, nd3 nd3Var) {
        if (i < 0) {
            throw new IllegalArgumentException("Invalid value index: " + i);
        }
        if (i >= r()) {
            A(i, nd3Var);
            return;
        }
        for (int intValue = ((Integer) this.m.lastKey()).intValue(); intValue >= i; intValue--) {
            SortedMap sortedMap = this.m;
            Integer valueOf = Integer.valueOf(intValue);
            nd3 nd3Var2 = (nd3) sortedMap.get(valueOf);
            if (nd3Var2 != null) {
                A(intValue + 1, nd3Var2);
                this.m.remove(valueOf);
            }
        }
        A(i, nd3Var);
    }

    public final void z(int i) {
        int intValue = ((Integer) this.m.lastKey()).intValue();
        if (i > intValue || i < 0) {
            return;
        }
        this.m.remove(Integer.valueOf(i));
        if (i == intValue) {
            SortedMap sortedMap = this.m;
            int i2 = i - 1;
            Integer valueOf = Integer.valueOf(i2);
            if (sortedMap.containsKey(valueOf) || i2 < 0) {
                return;
            }
            this.m.put(valueOf, nd3.e);
            return;
        }
        while (true) {
            i++;
            if (i > ((Integer) this.m.lastKey()).intValue()) {
                return;
            }
            SortedMap sortedMap2 = this.m;
            Integer valueOf2 = Integer.valueOf(i);
            nd3 nd3Var = (nd3) sortedMap2.get(valueOf2);
            if (nd3Var != null) {
                this.m.put(Integer.valueOf(i - 1), nd3Var);
                this.m.remove(valueOf2);
            }
        }
    }

    public bc3(List list) {
        this();
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                A(i, (nd3) list.get(i));
            }
        }
    }
}
