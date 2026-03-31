package defpackage;

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract /* synthetic */ class uf2 {
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0098, code lost:
    
        throw new java.lang.IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(defpackage.sf2 r9, defpackage.zb0 r10) {
        /*
            java.lang.String r0 = "<this>"
            defpackage.k61.e(r9, r0)
            java.lang.String r0 = "configuration"
            defpackage.k61.e(r10, r0)
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Set r1 = r9.x()
            int r2 = r1.size()
            boolean[] r3 = new boolean[r2]
            java.util.Iterator r1 = r1.iterator()
        L1d:
            boolean r4 = r1.hasNext()
            r5 = -1
            if (r4 == 0) goto L7b
            java.lang.Object r4 = r1.next()
            w81 r4 = (defpackage.w81) r4
            java.util.List r6 = r10.r
            int r6 = r6.size()
            int r6 = r6 + r5
            if (r6 < 0) goto L4b
        L33:
            int r7 = r6 + (-1)
            java.util.List r8 = r10.r
            java.lang.Object r8 = r8.get(r6)
            boolean r8 = r4.c(r8)
            if (r8 == 0) goto L46
            r5 = 1
            r3[r6] = r5
            r5 = r6
            goto L4b
        L46:
            if (r7 >= 0) goto L49
            goto L4b
        L49:
            r6 = r7
            goto L33
        L4b:
            if (r5 < 0) goto L57
            java.util.List r6 = r10.r
            java.lang.Object r5 = r6.get(r5)
            r0.put(r4, r5)
            goto L1d
        L57:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "A required auto migration spec ("
            r9.append(r10)
            java.lang.String r10 = r4.a()
            r9.append(r10)
            java.lang.String r10 = ") is missing in the database configuration."
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        L7b:
            java.util.List r1 = r10.r
            int r1 = r1.size()
            int r1 = r1 + r5
            if (r1 < 0) goto L99
        L84:
            int r4 = r1 + (-1)
            if (r1 >= r2) goto L91
            boolean r1 = r3[r1]
            if (r1 == 0) goto L91
            if (r4 >= 0) goto L8f
            goto L99
        L8f:
            r1 = r4
            goto L84
        L91:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder."
            r9.<init>(r10)
            throw r9
        L99:
            java.util.List r9 = r9.j(r0)
            java.util.Iterator r9 = r9.iterator()
        La1:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto Lbf
            java.lang.Object r0 = r9.next()
            pl1 r0 = (defpackage.pl1) r0
            sf2$e r1 = r10.d
            int r2 = r0.a
            int r3 = r0.b
            boolean r1 = r1.c(r2, r3)
            if (r1 != 0) goto La1
            sf2$e r1 = r10.d
            r1.a(r0)
            goto La1
        Lbf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf2.a(sf2, zb0):void");
    }

    public static final void b(Set set, Set set2) {
        k61.e(set, "migrationStartAndEndVersions");
        k61.e(set2, "migrationsNotRequiredFrom");
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int intValue = ((Number) it.next()).intValue();
            if (set2.contains(Integer.valueOf(intValue))) {
                throw new IllegalArgumentException(("Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: " + intValue).toString());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0068 A[LOOP:1: B:5:0x0039->B:17:0x0068, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0072 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void c(defpackage.sf2 r9, defpackage.zb0 r10) {
        /*
            java.lang.String r0 = "<this>"
            defpackage.k61.e(r9, r0)
            java.lang.String r0 = "configuration"
            defpackage.k61.e(r10, r0)
            java.util.Map r0 = r9.A()
            int r1 = r0.size()
            boolean[] r1 = new boolean[r1]
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L1c:
            boolean r2 = r0.hasNext()
            r3 = -1
            if (r2 == 0) goto La2
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r4 = r2.getKey()
            w81 r4 = (defpackage.w81) r4
            java.lang.Object r2 = r2.getValue()
            java.util.List r2 = (java.util.List) r2
            java.util.Iterator r2 = r2.iterator()
        L39:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L1c
            java.lang.Object r5 = r2.next()
            w81 r5 = (defpackage.w81) r5
            java.util.List r6 = r10.q
            int r6 = r6.size()
            int r6 = r6 + r3
            if (r6 < 0) goto L65
        L4e:
            int r7 = r6 + (-1)
            java.util.List r8 = r10.q
            java.lang.Object r8 = r8.get(r6)
            boolean r8 = r5.c(r8)
            if (r8 == 0) goto L60
            r7 = 1
            r1[r6] = r7
            goto L66
        L60:
            if (r7 >= 0) goto L63
            goto L65
        L63:
            r6 = r7
            goto L4e
        L65:
            r6 = r3
        L66:
            if (r6 < 0) goto L72
            java.util.List r7 = r10.q
            java.lang.Object r6 = r7.get(r6)
            r9.e(r5, r6)
            goto L39
        L72:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "A required type converter ("
            r9.append(r10)
            java.lang.String r10 = r5.a()
            r9.append(r10)
            java.lang.String r10 = ") for "
            r9.append(r10)
            java.lang.String r10 = r4.a()
            r9.append(r10)
            java.lang.String r10 = " is missing in the database configuration."
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        La2:
            java.util.List r9 = r10.q
            int r9 = r9.size()
            int r9 = r9 + r3
            if (r9 < 0) goto Ld8
        Lab:
            int r0 = r9 + (-1)
            boolean r2 = r1[r9]
            if (r2 == 0) goto Lb6
            if (r0 >= 0) goto Lb4
            goto Ld8
        Lb4:
            r9 = r0
            goto Lab
        Lb6:
            java.util.List r10 = r10.q
            java.lang.Object r9 = r10.get(r9)
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Unexpected type converter "
            r0.append(r1)
            r0.append(r9)
            java.lang.String r9 = ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder."
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            r10.<init>(r9)
            throw r10
        Ld8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf2.c(sf2, zb0):void");
    }
}
