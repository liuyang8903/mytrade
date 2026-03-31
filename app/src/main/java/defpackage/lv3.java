package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class lv3 extends mv3 {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    lv3(java.lang.String r2, java.lang.String r3, java.lang.Character r4) {
        /*
            r1 = this;
            hv3 r0 = new hv3
            char[] r3 = r3.toCharArray()
            r0.<init>(r2, r3)
            r1.<init>(r0, r4)
            char[] r2 = defpackage.hv3.c(r0)
            int r2 = r2.length
            r3 = 64
            if (r2 != r3) goto L17
            r2 = 1
            goto L18
        L17:
            r2 = 0
        L18:
            defpackage.it3.c(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv3.<init>(java.lang.String, java.lang.String, java.lang.Character):void");
    }

    @Override // defpackage.mv3, defpackage.qv3
    final void a(Appendable appendable, byte[] bArr, int i, int i2) {
        int i3 = 0;
        it3.e(0, i2, bArr.length);
        for (int i4 = i2; i4 >= 3; i4 -= 3) {
            int i5 = bArr[i3] & 255;
            int i6 = ((bArr[i3 + 1] & 255) << 8) | (i5 << 16) | (bArr[i3 + 2] & 255);
            appendable.append(this.f.a(i6 >>> 18));
            appendable.append(this.f.a((i6 >>> 12) & 63));
            appendable.append(this.f.a((i6 >>> 6) & 63));
            appendable.append(this.f.a(i6 & 63));
            i3 += 3;
        }
        if (i3 < i2) {
            e(appendable, bArr, i3, i2 - i3);
        }
    }
}
