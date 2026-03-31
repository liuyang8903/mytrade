package defpackage;

import defpackage.n52;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class jo1 extends n52 {
    private final Map a;
    private final v8 b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends x91 implements nv0 {
        public static final a m = new a();

        a() {
            super(1);
        }

        @Override // defpackage.nv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(Map.Entry entry) {
            k61.e(entry, "entry");
            Object value = entry.getValue();
            return "  " + ((n52.a) entry.getKey()).a() + " = " + (value instanceof byte[] ? f8.X((byte[]) value, ", ", "[", "]", 0, null, null, 56, null) : String.valueOf(entry.getValue()));
        }
    }

    public /* synthetic */ jo1(Map map, boolean z, int i, qc0 qc0Var) {
        this((i & 1) != 0 ? new LinkedHashMap() : map, (i & 2) != 0 ? true : z);
    }

    @Override // defpackage.n52
    public Map a() {
        i12 i12Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(jc2.a(lh1.e(j20.t(entrySet, 10)), 16));
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                Object key = entry.getKey();
                byte[] bArr = (byte[]) value;
                byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                k61.d(copyOf, "copyOf(this, size)");
                i12Var = new i12(key, copyOf);
            } else {
                i12Var = new i12(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(i12Var.c(), i12Var.d());
        }
        return u3.b(linkedHashMap);
    }

    @Override // defpackage.n52
    public Object b(n52.a aVar) {
        k61.e(aVar, "key");
        Object obj = this.a.get(aVar);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        k61.d(copyOf, "copyOf(this, size)");
        return copyOf;
    }

    public final void e() {
        if (this.b.a()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0066 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[LOOP:0: B:15:0x002e->B:30:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof defpackage.jo1
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            jo1 r6 = (defpackage.jo1) r6
            java.util.Map r0 = r6.a
            java.util.Map r2 = r5.a
            r3 = 1
            if (r0 != r2) goto L10
            return r3
        L10:
            int r0 = r0.size()
            java.util.Map r2 = r5.a
            int r2 = r2.size()
            if (r0 == r2) goto L1d
            return r1
        L1d:
            java.util.Map r6 = r6.a
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L26
            return r3
        L26:
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L2e:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L67
            java.lang.Object r0 = r6.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.util.Map r2 = r5.a
            java.lang.Object r4 = r0.getKey()
            java.lang.Object r2 = r2.get(r4)
            if (r2 == 0) goto L63
            java.lang.Object r0 = r0.getValue()
            boolean r4 = r0 instanceof byte[]
            if (r4 == 0) goto L5e
            boolean r4 = r2 instanceof byte[]
            if (r4 == 0) goto L63
            byte[] r0 = (byte[]) r0
            byte[] r2 = (byte[]) r2
            boolean r0 = java.util.Arrays.equals(r0, r2)
            if (r0 == 0) goto L63
            r0 = r3
            goto L64
        L5e:
            boolean r0 = defpackage.k61.a(r0, r2)
            goto L64
        L63:
            r0 = r1
        L64:
            if (r0 != 0) goto L2e
            return r1
        L67:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jo1.equals(java.lang.Object):boolean");
    }

    public final void f() {
        this.b.b(true);
    }

    public final void g(n52.b... bVarArr) {
        k61.e(bVarArr, "pairs");
        e();
        if (bVarArr.length <= 0) {
            return;
        }
        n52.b bVar = bVarArr[0];
        throw null;
    }

    public final Object h(n52.a aVar) {
        k61.e(aVar, "key");
        e();
        return this.a.remove(aVar);
    }

    public int hashCode() {
        Iterator it = this.a.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            i += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return i;
    }

    public final void i(n52.a aVar, Object obj) {
        k61.e(aVar, "key");
        j(aVar, obj);
    }

    public final void j(n52.a aVar, Object obj) {
        k61.e(aVar, "key");
        e();
        if (obj == null) {
            h(aVar);
            return;
        }
        if (obj instanceof Set) {
            this.a.put(aVar, u3.a((Set) obj));
            return;
        }
        if (!(obj instanceof byte[])) {
            this.a.put(aVar, obj);
            return;
        }
        Map map = this.a;
        byte[] bArr = (byte[]) obj;
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        k61.d(copyOf, "copyOf(this, size)");
        map.put(aVar, copyOf);
    }

    public String toString() {
        return j20.c0(this.a.entrySet(), ",\n", "{\n", "\n}", 0, null, a.m, 24, null);
    }

    public jo1(Map map, boolean z) {
        k61.e(map, "preferencesMap");
        this.a = map;
        this.b = new v8(z);
    }
}
