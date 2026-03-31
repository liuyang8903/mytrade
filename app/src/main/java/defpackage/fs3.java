package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class fs3 implements Iterable, rt3, gt3 {
    final SortedMap m;
    final Map n;

    public fs3() {
        this.m = new TreeMap();
        this.n = new TreeMap();
    }

    public final void B(int i, rt3 rt3Var) {
        if (i > 32468) {
            throw new IllegalStateException("Array too large");
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException("Out of bounds index: " + i);
        }
        if (rt3Var == null) {
            this.m.remove(Integer.valueOf(i));
        } else {
            this.m.put(Integer.valueOf(i), rt3Var);
        }
    }

    public final boolean C(int i) {
        if (i >= 0 && i <= ((Integer) this.m.lastKey()).intValue()) {
            return this.m.containsKey(Integer.valueOf(i));
        }
        throw new IndexOutOfBoundsException("Out of bounds index: " + i);
    }

    @Override // defpackage.gt3
    public final boolean a(String str) {
        return "length".equals(str) || this.n.containsKey(str);
    }

    @Override // defpackage.rt3
    public final rt3 d() {
        fs3 fs3Var = new fs3();
        for (Map.Entry entry : this.m.entrySet()) {
            if (entry.getValue() instanceof gt3) {
                fs3Var.m.put((Integer) entry.getKey(), (rt3) entry.getValue());
            } else {
                fs3Var.m.put((Integer) entry.getKey(), ((rt3) entry.getValue()).d());
            }
        }
        return fs3Var;
    }

    @Override // defpackage.rt3
    public final Double e() {
        return this.m.size() == 1 ? r(0).e() : this.m.size() <= 0 ? Double.valueOf(0.0d) : Double.valueOf(Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fs3)) {
            return false;
        }
        fs3 fs3Var = (fs3) obj;
        if (p() != fs3Var.p()) {
            return false;
        }
        if (this.m.isEmpty()) {
            return fs3Var.m.isEmpty();
        }
        for (int intValue = ((Integer) this.m.firstKey()).intValue(); intValue <= ((Integer) this.m.lastKey()).intValue(); intValue++) {
            if (!r(intValue).equals(fs3Var.r(intValue))) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.rt3
    public final String f() {
        return s(",");
    }

    @Override // defpackage.rt3
    public final Boolean h() {
        return Boolean.TRUE;
    }

    public final int hashCode() {
        return this.m.hashCode() * 31;
    }

    @Override // defpackage.rt3
    public final Iterator i() {
        return new xr3(this, this.m.keySet().iterator(), this.n.keySet().iterator());
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new as3(this);
    }

    @Override // defpackage.rt3
    public final rt3 k(String str, v14 v14Var, List list) {
        return ("concat".equals(str) || "every".equals(str) || "filter".equals(str) || "forEach".equals(str) || "indexOf".equals(str) || "join".equals(str) || "lastIndexOf".equals(str) || "map".equals(str) || "pop".equals(str) || "push".equals(str) || "reduce".equals(str) || "reduceRight".equals(str) || "reverse".equals(str) || "shift".equals(str) || "slice".equals(str) || "some".equals(str) || "sort".equals(str) || "splice".equals(str) || "toString".equals(str) || "unshift".equals(str)) ? gv3.a(str, this, v14Var, list) : bt3.a(this, new au3(str), v14Var, list);
    }

    @Override // defpackage.gt3
    public final void m(String str, rt3 rt3Var) {
        if (rt3Var == null) {
            this.n.remove(str);
        } else {
            this.n.put(str, rt3Var);
        }
    }

    @Override // defpackage.gt3
    public final rt3 n(String str) {
        rt3 rt3Var;
        return "length".equals(str) ? new ss3(Double.valueOf(p())) : (!a(str) || (rt3Var = (rt3) this.n.get(str)) == null) ? rt3.e : rt3Var;
    }

    public final int o() {
        return this.m.size();
    }

    public final int p() {
        if (this.m.isEmpty()) {
            return 0;
        }
        return ((Integer) this.m.lastKey()).intValue() + 1;
    }

    public final rt3 r(int i) {
        rt3 rt3Var;
        if (i < p()) {
            return (!C(i) || (rt3Var = (rt3) this.m.get(Integer.valueOf(i))) == null) ? rt3.e : rt3Var;
        }
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    public final String s(String str) {
        if (str == null) {
            str = "";
        }
        StringBuilder sb = new StringBuilder();
        if (!this.m.isEmpty()) {
            for (int i = 0; i < p(); i++) {
                rt3 r = r(i);
                sb.append(str);
                if (!(r instanceof cu3) && !(r instanceof mt3)) {
                    sb.append(r.f());
                }
            }
            sb.delete(0, str.length());
        }
        return sb.toString();
    }

    public final Iterator t() {
        return this.m.keySet().iterator();
    }

    public final String toString() {
        return s(",");
    }

    public final List w() {
        ArrayList arrayList = new ArrayList(p());
        for (int i = 0; i < p(); i++) {
            arrayList.add(r(i));
        }
        return arrayList;
    }

    public final void x() {
        this.m.clear();
    }

    public final void y(int i, rt3 rt3Var) {
        if (i < 0) {
            throw new IllegalArgumentException("Invalid value index: " + i);
        }
        if (i >= p()) {
            B(i, rt3Var);
            return;
        }
        for (int intValue = ((Integer) this.m.lastKey()).intValue(); intValue >= i; intValue--) {
            SortedMap sortedMap = this.m;
            Integer valueOf = Integer.valueOf(intValue);
            rt3 rt3Var2 = (rt3) sortedMap.get(valueOf);
            if (rt3Var2 != null) {
                B(intValue + 1, rt3Var2);
                this.m.remove(valueOf);
            }
        }
        B(i, rt3Var);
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
            this.m.put(valueOf, rt3.e);
            return;
        }
        while (true) {
            i++;
            if (i > ((Integer) this.m.lastKey()).intValue()) {
                return;
            }
            SortedMap sortedMap2 = this.m;
            Integer valueOf2 = Integer.valueOf(i);
            rt3 rt3Var = (rt3) sortedMap2.get(valueOf2);
            if (rt3Var != null) {
                this.m.put(Integer.valueOf(i - 1), rt3Var);
                this.m.remove(valueOf2);
            }
        }
    }

    public fs3(List list) {
        this();
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                B(i, (rt3) list.get(i));
            }
        }
    }
}
