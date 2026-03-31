package okio.internal;

import defpackage.dw0;
import defpackage.f8;
import defpackage.k61;
import okio.Buffer;
import okio.ByteString;
import okio.C0203SegmentedByteString;
import okio.Segment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* renamed from: okio.internal.-SegmentedByteString, reason: invalid class name */
/* loaded from: classes2.dex */
public final class SegmentedByteString {
    public static final int binarySearch(int[] iArr, int i, int i2, int i3) {
        k61.e(iArr, "<this>");
        int i4 = i3 - 1;
        while (i2 <= i4) {
            int i5 = (i2 + i4) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i) {
                i2 = i5 + 1;
            } else {
                if (i6 <= i) {
                    return i5;
                }
                i4 = i5 - 1;
            }
        }
        return (-i2) - 1;
    }

    public static final void commonCopyInto(C0203SegmentedByteString c0203SegmentedByteString, int i, byte[] bArr, int i2, int i3) {
        k61.e(c0203SegmentedByteString, "<this>");
        k61.e(bArr, "target");
        long j = i3;
        okio.SegmentedByteString.checkOffsetAndCount(c0203SegmentedByteString.size(), i, j);
        okio.SegmentedByteString.checkOffsetAndCount(bArr.length, i2, j);
        int i4 = i3 + i;
        int segment = segment(c0203SegmentedByteString, i);
        while (i < i4) {
            int i5 = segment == 0 ? 0 : c0203SegmentedByteString.getDirectory$okio()[segment - 1];
            int i6 = c0203SegmentedByteString.getDirectory$okio()[segment] - i5;
            int i7 = c0203SegmentedByteString.getDirectory$okio()[c0203SegmentedByteString.getSegments$okio().length + segment];
            int min = Math.min(i4, i6 + i5) - i;
            int i8 = i7 + (i - i5);
            f8.f(c0203SegmentedByteString.getSegments$okio()[segment], bArr, i2, i8, i8 + min);
            i2 += min;
            i += min;
            segment++;
        }
    }

    public static final boolean commonEquals(C0203SegmentedByteString c0203SegmentedByteString, Object obj) {
        k61.e(c0203SegmentedByteString, "<this>");
        if (obj == c0203SegmentedByteString) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == c0203SegmentedByteString.size() && c0203SegmentedByteString.rangeEquals(0, byteString, 0, c0203SegmentedByteString.size())) {
                return true;
            }
        }
        return false;
    }

    public static final int commonGetSize(C0203SegmentedByteString c0203SegmentedByteString) {
        k61.e(c0203SegmentedByteString, "<this>");
        return c0203SegmentedByteString.getDirectory$okio()[c0203SegmentedByteString.getSegments$okio().length - 1];
    }

    public static final int commonHashCode(C0203SegmentedByteString c0203SegmentedByteString) {
        k61.e(c0203SegmentedByteString, "<this>");
        int hashCode$okio = c0203SegmentedByteString.getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int length = c0203SegmentedByteString.getSegments$okio().length;
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        while (i < length) {
            int i4 = c0203SegmentedByteString.getDirectory$okio()[length + i];
            int i5 = c0203SegmentedByteString.getDirectory$okio()[i];
            byte[] bArr = c0203SegmentedByteString.getSegments$okio()[i];
            int i6 = (i5 - i3) + i4;
            while (i4 < i6) {
                i2 = (i2 * 31) + bArr[i4];
                i4++;
            }
            i++;
            i3 = i5;
        }
        c0203SegmentedByteString.setHashCode$okio(i2);
        return i2;
    }

    public static final byte commonInternalGet(C0203SegmentedByteString c0203SegmentedByteString, int i) {
        k61.e(c0203SegmentedByteString, "<this>");
        okio.SegmentedByteString.checkOffsetAndCount(c0203SegmentedByteString.getDirectory$okio()[c0203SegmentedByteString.getSegments$okio().length - 1], i, 1L);
        int segment = segment(c0203SegmentedByteString, i);
        return c0203SegmentedByteString.getSegments$okio()[segment][(i - (segment == 0 ? 0 : c0203SegmentedByteString.getDirectory$okio()[segment - 1])) + c0203SegmentedByteString.getDirectory$okio()[c0203SegmentedByteString.getSegments$okio().length + segment]];
    }

    public static final boolean commonRangeEquals(C0203SegmentedByteString c0203SegmentedByteString, int i, ByteString byteString, int i2, int i3) {
        k61.e(c0203SegmentedByteString, "<this>");
        k61.e(byteString, "other");
        if (i < 0 || i > c0203SegmentedByteString.size() - i3) {
            return false;
        }
        int i4 = i3 + i;
        int segment = segment(c0203SegmentedByteString, i);
        while (i < i4) {
            int i5 = segment == 0 ? 0 : c0203SegmentedByteString.getDirectory$okio()[segment - 1];
            int i6 = c0203SegmentedByteString.getDirectory$okio()[segment] - i5;
            int i7 = c0203SegmentedByteString.getDirectory$okio()[c0203SegmentedByteString.getSegments$okio().length + segment];
            int min = Math.min(i4, i6 + i5) - i;
            if (!byteString.rangeEquals(i2, c0203SegmentedByteString.getSegments$okio()[segment], i7 + (i - i5), min)) {
                return false;
            }
            i2 += min;
            i += min;
            segment++;
        }
        return true;
    }

    public static final ByteString commonSubstring(C0203SegmentedByteString c0203SegmentedByteString, int i, int i2) {
        k61.e(c0203SegmentedByteString, "<this>");
        int resolveDefaultParameter = okio.SegmentedByteString.resolveDefaultParameter(c0203SegmentedByteString, i2);
        if (i < 0) {
            throw new IllegalArgumentException(("beginIndex=" + i + " < 0").toString());
        }
        if (resolveDefaultParameter > c0203SegmentedByteString.size()) {
            throw new IllegalArgumentException(("endIndex=" + resolveDefaultParameter + " > length(" + c0203SegmentedByteString.size() + ')').toString());
        }
        int i3 = resolveDefaultParameter - i;
        if (i3 < 0) {
            throw new IllegalArgumentException(("endIndex=" + resolveDefaultParameter + " < beginIndex=" + i).toString());
        }
        if (i == 0 && resolveDefaultParameter == c0203SegmentedByteString.size()) {
            return c0203SegmentedByteString;
        }
        if (i == resolveDefaultParameter) {
            return ByteString.EMPTY;
        }
        int segment = segment(c0203SegmentedByteString, i);
        int segment2 = segment(c0203SegmentedByteString, resolveDefaultParameter - 1);
        byte[][] bArr = (byte[][]) f8.p(c0203SegmentedByteString.getSegments$okio(), segment, segment2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (segment <= segment2) {
            int i4 = segment;
            int i5 = 0;
            while (true) {
                iArr[i5] = Math.min(c0203SegmentedByteString.getDirectory$okio()[i4] - i, i3);
                int i6 = i5 + 1;
                iArr[i5 + bArr.length] = c0203SegmentedByteString.getDirectory$okio()[c0203SegmentedByteString.getSegments$okio().length + i4];
                if (i4 == segment2) {
                    break;
                }
                i4++;
                i5 = i6;
            }
        }
        int i7 = segment != 0 ? c0203SegmentedByteString.getDirectory$okio()[segment - 1] : 0;
        int length = bArr.length;
        iArr[length] = iArr[length] + (i - i7);
        return new C0203SegmentedByteString(bArr, iArr);
    }

    public static final byte[] commonToByteArray(C0203SegmentedByteString c0203SegmentedByteString) {
        k61.e(c0203SegmentedByteString, "<this>");
        byte[] bArr = new byte[c0203SegmentedByteString.size()];
        int length = c0203SegmentedByteString.getSegments$okio().length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int i4 = c0203SegmentedByteString.getDirectory$okio()[length + i];
            int i5 = c0203SegmentedByteString.getDirectory$okio()[i];
            int i6 = i5 - i2;
            f8.f(c0203SegmentedByteString.getSegments$okio()[i], bArr, i3, i4, i4 + i6);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    public static final void commonWrite(C0203SegmentedByteString c0203SegmentedByteString, Buffer buffer, int i, int i2) {
        k61.e(c0203SegmentedByteString, "<this>");
        k61.e(buffer, "buffer");
        int i3 = i + i2;
        int segment = segment(c0203SegmentedByteString, i);
        while (i < i3) {
            int i4 = segment == 0 ? 0 : c0203SegmentedByteString.getDirectory$okio()[segment - 1];
            int i5 = c0203SegmentedByteString.getDirectory$okio()[segment] - i4;
            int i6 = c0203SegmentedByteString.getDirectory$okio()[c0203SegmentedByteString.getSegments$okio().length + segment];
            int min = Math.min(i3, i5 + i4) - i;
            int i7 = i6 + (i - i4);
            Segment segment2 = new Segment(c0203SegmentedByteString.getSegments$okio()[segment], i7, i7 + min, true, false);
            Segment segment3 = buffer.head;
            if (segment3 == null) {
                segment2.prev = segment2;
                segment2.next = segment2;
                buffer.head = segment2;
            } else {
                k61.b(segment3);
                Segment segment4 = segment3.prev;
                k61.b(segment4);
                segment4.push(segment2);
            }
            i += min;
            segment++;
        }
        buffer.setSize$okio(buffer.size() + i2);
    }

    public static final void forEachSegment(C0203SegmentedByteString c0203SegmentedByteString, dw0 dw0Var) {
        k61.e(c0203SegmentedByteString, "<this>");
        k61.e(dw0Var, "action");
        int length = c0203SegmentedByteString.getSegments$okio().length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = c0203SegmentedByteString.getDirectory$okio()[length + i];
            int i4 = c0203SegmentedByteString.getDirectory$okio()[i];
            dw0Var.b(c0203SegmentedByteString.getSegments$okio()[i], Integer.valueOf(i3), Integer.valueOf(i4 - i2));
            i++;
            i2 = i4;
        }
    }

    public static final int segment(C0203SegmentedByteString c0203SegmentedByteString, int i) {
        k61.e(c0203SegmentedByteString, "<this>");
        int binarySearch = binarySearch(c0203SegmentedByteString.getDirectory$okio(), i + 1, 0, c0203SegmentedByteString.getSegments$okio().length);
        return binarySearch >= 0 ? binarySearch : ~binarySearch;
    }

    private static final void forEachSegment(C0203SegmentedByteString c0203SegmentedByteString, int i, int i2, dw0 dw0Var) {
        int segment = segment(c0203SegmentedByteString, i);
        while (i < i2) {
            int i3 = segment == 0 ? 0 : c0203SegmentedByteString.getDirectory$okio()[segment - 1];
            int i4 = c0203SegmentedByteString.getDirectory$okio()[segment] - i3;
            int i5 = c0203SegmentedByteString.getDirectory$okio()[c0203SegmentedByteString.getSegments$okio().length + segment];
            int min = Math.min(i2, i4 + i3) - i;
            dw0Var.b(c0203SegmentedByteString.getSegments$okio()[segment], Integer.valueOf(i5 + (i - i3)), Integer.valueOf(min));
            i += min;
            segment++;
        }
    }

    public static final boolean commonRangeEquals(C0203SegmentedByteString c0203SegmentedByteString, int i, byte[] bArr, int i2, int i3) {
        k61.e(c0203SegmentedByteString, "<this>");
        k61.e(bArr, "other");
        if (i < 0 || i > c0203SegmentedByteString.size() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int i4 = i3 + i;
        int segment = segment(c0203SegmentedByteString, i);
        while (i < i4) {
            int i5 = segment == 0 ? 0 : c0203SegmentedByteString.getDirectory$okio()[segment - 1];
            int i6 = c0203SegmentedByteString.getDirectory$okio()[segment] - i5;
            int i7 = c0203SegmentedByteString.getDirectory$okio()[c0203SegmentedByteString.getSegments$okio().length + segment];
            int min = Math.min(i4, i6 + i5) - i;
            if (!okio.SegmentedByteString.arrayRangeEquals(c0203SegmentedByteString.getSegments$okio()[segment], i7 + (i - i5), bArr, i2, min)) {
                return false;
            }
            i2 += min;
            i += min;
            segment++;
        }
        return true;
    }
}
