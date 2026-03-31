package okio;

import defpackage.k61;
import defpackage.nv0;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes2.dex */
public final class Utf8 {
    public static final int HIGH_SURROGATE_HEADER = 55232;
    public static final int LOG_SURROGATE_HEADER = 56320;
    public static final int MASK_2BYTES = 3968;
    public static final int MASK_3BYTES = -123008;
    public static final int MASK_4BYTES = 3678080;
    public static final byte REPLACEMENT_BYTE = 63;
    public static final char REPLACEMENT_CHARACTER = 65533;
    public static final int REPLACEMENT_CODE_POINT = 65533;

    public static final boolean isIsoControl(int i) {
        if (i < 0 || i >= 32) {
            return 127 <= i && i < 160;
        }
        return true;
    }

    public static final boolean isUtf8Continuation(byte b) {
        return (b & 192) == 128;
    }

    public static final int process2Utf8Bytes(byte[] bArr, int i, int i2, nv0 nv0Var) {
        Integer valueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        k61.e(bArr, "<this>");
        k61.e(nv0Var, "yield");
        int i3 = i + 1;
        if (i2 <= i3) {
            nv0Var.invoke(valueOf);
            return 1;
        }
        byte b = bArr[i];
        byte b2 = bArr[i3];
        if ((b2 & 192) != 128) {
            nv0Var.invoke(valueOf);
            return 1;
        }
        int i4 = (b2 ^ 3968) ^ (b << 6);
        if (i4 < 128) {
            nv0Var.invoke(valueOf);
            return 2;
        }
        nv0Var.invoke(Integer.valueOf(i4));
        return 2;
    }

    public static final int process3Utf8Bytes(byte[] bArr, int i, int i2, nv0 nv0Var) {
        Integer valueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        k61.e(bArr, "<this>");
        k61.e(nv0Var, "yield");
        int i3 = i + 2;
        if (i2 <= i3) {
            nv0Var.invoke(valueOf);
            int i4 = i + 1;
            return (i2 <= i4 || (bArr[i4] & 192) != 128) ? 1 : 2;
        }
        byte b = bArr[i];
        byte b2 = bArr[i + 1];
        if ((b2 & 192) != 128) {
            nv0Var.invoke(valueOf);
            return 1;
        }
        byte b3 = bArr[i3];
        if ((b3 & 192) != 128) {
            nv0Var.invoke(valueOf);
            return 2;
        }
        int i5 = ((b3 ^ (-123008)) ^ (b2 << 6)) ^ (b << 12);
        if (i5 < 2048) {
            nv0Var.invoke(valueOf);
            return 3;
        }
        if (55296 > i5 || i5 >= 57344) {
            nv0Var.invoke(Integer.valueOf(i5));
            return 3;
        }
        nv0Var.invoke(valueOf);
        return 3;
    }

    public static final int process4Utf8Bytes(byte[] bArr, int i, int i2, nv0 nv0Var) {
        Integer valueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        k61.e(bArr, "<this>");
        k61.e(nv0Var, "yield");
        int i3 = i + 3;
        if (i2 <= i3) {
            nv0Var.invoke(valueOf);
            int i4 = i + 1;
            if (i2 <= i4 || (bArr[i4] & 192) != 128) {
                return 1;
            }
            int i5 = i + 2;
            return (i2 <= i5 || (bArr[i5] & 192) != 128) ? 2 : 3;
        }
        byte b = bArr[i];
        byte b2 = bArr[i + 1];
        if ((b2 & 192) != 128) {
            nv0Var.invoke(valueOf);
            return 1;
        }
        byte b3 = bArr[i + 2];
        if ((b3 & 192) != 128) {
            nv0Var.invoke(valueOf);
            return 2;
        }
        byte b4 = bArr[i3];
        if ((b4 & 192) != 128) {
            nv0Var.invoke(valueOf);
            return 3;
        }
        int i6 = (((b4 ^ 3678080) ^ (b3 << 6)) ^ (b2 << 12)) ^ (b << 18);
        if (i6 > 1114111) {
            nv0Var.invoke(valueOf);
            return 4;
        }
        if (55296 <= i6 && i6 < 57344) {
            nv0Var.invoke(valueOf);
            return 4;
        }
        if (i6 < 65536) {
            nv0Var.invoke(valueOf);
            return 4;
        }
        nv0Var.invoke(Integer.valueOf(i6));
        return 4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00f1, code lost:
    
        if ((r12[r2] & 192) == 128) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0088, code lost:
    
        if ((r12[r2] & 192) == 128) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void processUtf16Chars(byte[] r12, int r13, int r14, defpackage.nv0 r15) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Utf8.processUtf16Chars(byte[], int, int, nv0):void");
    }

    public static final void processUtf8Bytes(String str, int i, int i2, nv0 nv0Var) {
        int i3;
        char charAt;
        k61.e(str, "<this>");
        k61.e(nv0Var, "yield");
        while (i < i2) {
            char charAt2 = str.charAt(i);
            if (k61.g(charAt2, ChatMessage.IS_IMAGE) < 0) {
                nv0Var.invoke(Byte.valueOf((byte) charAt2));
                i++;
                while (i < i2 && k61.g(str.charAt(i), ChatMessage.IS_IMAGE) < 0) {
                    nv0Var.invoke(Byte.valueOf((byte) str.charAt(i)));
                    i++;
                }
            } else {
                if (k61.g(charAt2, 2048) < 0) {
                    nv0Var.invoke(Byte.valueOf((byte) ((charAt2 >> 6) | 192)));
                    nv0Var.invoke(Byte.valueOf((byte) ((charAt2 & '?') | ChatMessage.IS_IMAGE)));
                } else if (55296 > charAt2 || charAt2 >= 57344) {
                    nv0Var.invoke(Byte.valueOf((byte) ((charAt2 >> '\f') | 224)));
                    nv0Var.invoke(Byte.valueOf((byte) (((charAt2 >> 6) & 63) | ChatMessage.IS_IMAGE)));
                    nv0Var.invoke(Byte.valueOf((byte) ((charAt2 & '?') | ChatMessage.IS_IMAGE)));
                } else if (k61.g(charAt2, 56319) > 0 || i2 <= (i3 = i + 1) || 56320 > (charAt = str.charAt(i3)) || charAt >= 57344) {
                    nv0Var.invoke(Byte.valueOf(REPLACEMENT_BYTE));
                } else {
                    int charAt3 = ((charAt2 << '\n') + str.charAt(i3)) - 56613888;
                    nv0Var.invoke(Byte.valueOf((byte) ((charAt3 >> 18) | 240)));
                    nv0Var.invoke(Byte.valueOf((byte) (((charAt3 >> 12) & 63) | ChatMessage.IS_IMAGE)));
                    nv0Var.invoke(Byte.valueOf((byte) (((charAt3 >> 6) & 63) | ChatMessage.IS_IMAGE)));
                    nv0Var.invoke(Byte.valueOf((byte) ((charAt3 & 63) | ChatMessage.IS_IMAGE)));
                    i += 2;
                }
                i++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00dc, code lost:
    
        if ((r11[r1] & 192) == 128) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x007d, code lost:
    
        if ((r11[r1] & 192) == 128) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void processUtf8CodePoints(byte[] r11, int r12, int r13, defpackage.nv0 r14) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Utf8.processUtf8CodePoints(byte[], int, int, nv0):void");
    }

    public static final long size(String str) {
        k61.e(str, "<this>");
        return size$default(str, 0, 0, 3, null);
    }

    public static /* synthetic */ long size$default(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return size(str, i, i2);
    }

    public static final long size(String str, int i) {
        k61.e(str, "<this>");
        return size$default(str, i, 0, 2, null);
    }

    public static final long size(String str, int i, int i2) {
        int i3;
        k61.e(str, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i).toString());
        }
        if (i2 >= i) {
            if (i2 > str.length()) {
                throw new IllegalArgumentException(("endIndex > string.length: " + i2 + " > " + str.length()).toString());
            }
            long j = 0;
            while (i < i2) {
                char charAt = str.charAt(i);
                if (charAt < 128) {
                    j++;
                } else {
                    if (charAt < 2048) {
                        i3 = 2;
                    } else if (charAt < 55296 || charAt > 57343) {
                        i3 = 3;
                    } else {
                        int i4 = i + 1;
                        char charAt2 = i4 < i2 ? str.charAt(i4) : (char) 0;
                        if (charAt > 56319 || charAt2 < 56320 || charAt2 > 57343) {
                            j++;
                            i = i4;
                        } else {
                            j += 4;
                            i += 2;
                        }
                    }
                    j += i3;
                }
                i++;
            }
            return j;
        }
        throw new IllegalArgumentException(("endIndex < beginIndex: " + i2 + " < " + i).toString());
    }
}
