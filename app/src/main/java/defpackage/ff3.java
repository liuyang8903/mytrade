package defpackage;

import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class ff3 extends if3 {
    final char[] h;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    ff3(java.lang.String r4, java.lang.String r5) {
        /*
            r3 = this;
            df3 r4 = new df3
            java.lang.String r5 = "base16()"
            java.lang.String r0 = "0123456789ABCDEF"
            char[] r0 = r0.toCharArray()
            r4.<init>(r5, r0)
            r5 = 0
            r3.<init>(r4, r5)
            r5 = 512(0x200, float:7.17E-43)
            char[] r5 = new char[r5]
            r3.h = r5
            char[] r5 = defpackage.df3.c(r4)
            int r5 = r5.length
            r0 = 16
            r1 = 0
            if (r5 != r0) goto L23
            r5 = 1
            goto L24
        L23:
            r5 = 0
        L24:
            defpackage.ed3.c(r5)
        L27:
            r5 = 256(0x100, float:3.59E-43)
            if (r1 >= r5) goto L44
            char[] r5 = r3.h
            int r0 = r1 >>> 4
            char r0 = r4.a(r0)
            r5[r1] = r0
            char[] r5 = r3.h
            r0 = r1 | 256(0x100, float:3.59E-43)
            r2 = r1 & 15
            char r2 = r4.a(r2)
            r5[r0] = r2
            int r1 = r1 + 1
            goto L27
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff3.<init>(java.lang.String, java.lang.String):void");
    }

    @Override // defpackage.if3, defpackage.mf3
    final void a(Appendable appendable, byte[] bArr, int i, int i2) {
        ed3.e(0, i2, bArr.length);
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = bArr[i3] & 255;
            appendable.append(this.h[i4]);
            appendable.append(this.h[i4 | ChatMessage.NOT_SENT]);
        }
    }
}
