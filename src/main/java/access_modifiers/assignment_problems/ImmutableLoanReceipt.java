package access_modifiers.assignment_problems;

import java.util.Arrays;

public class ImmutableLoanReceipt {

    static class LoanReceipt {

        private final String memberId;
        private final String[] bookIds;

        public LoanReceipt(String memberId, String[] bookIds) {
            this.memberId = memberId;
            this.bookIds = Arrays.copyOf(bookIds, bookIds.length);
        }

        public String getMemberId() {
            return memberId;
        }

        public String[] getBookIds() {
            return Arrays.copyOf(bookIds, bookIds.length);
        }

        public LoanReceipt withCorrectedBookId(int index, String newId) {
            String[] correctedIds = Arrays.copyOf(bookIds, bookIds.length);
            correctedIds[index] = newId;

            return new LoanReceipt(memberId, correctedIds);
        }
    }

    static class ReferenceOnlyLoanReceipt extends LoanReceipt {

        private final String roomNumber;

        public ReferenceOnlyLoanReceipt(
                String memberId,
                String[] bookIds,
                String roomNumber) {

            super(memberId, bookIds);
            this.roomNumber = roomNumber;
        }

        public String getRoomNumber() {
            return roomNumber;
        }
    }

    static class CirculationLedger {

        private static String branchCode;

        static {
            branchCode = "PT-BRANCH-01";
        }

        static String processNightlyCirculation(LoanReceipt[] receipts) {

            int processed = 0;
            int nullSkipped = 0;
            int referenceOnly = 0;
            int regular = 0;

            for (LoanReceipt receipt : receipts) {

                if (receipt == null) {
                    nullSkipped++;
                    continue;
                }

                processed++;

                if (receipt instanceof ReferenceOnlyLoanReceipt) {
                    referenceOnly++;
                } else {
                    regular++;
                }
            }

            return processed + " processed | "
                    + nullSkipped + " null skipped | "
                    + referenceOnly + " reference-only | "
                    + regular + " regular";
        }
    }

    public static void main(String[] args) {

        LoanReceipt receipt = new LoanReceipt(
                "LIB-8841",
                new String[]{"BK-100", "BK-101"}
        );

        String[] ids = receipt.getBookIds();
        ids[0] = "HACKED";

        System.out.println(
                "Original first ID: "
                        + receipt.getBookIds()[0]
        );

        LoanReceipt corrected =
                receipt.withCorrectedBookId(1, "BK-102");

        System.out.println(
                "Original IDs: "
                        + Arrays.toString(receipt.getBookIds())
        );

        System.out.println(
                "Corrected IDs: "
                        + Arrays.toString(corrected.getBookIds())
        );

        LoanReceipt[] receipts = {
                new ReferenceOnlyLoanReceipt(
                        "LIB-8841",
                        new String[]{"BK-200"},
                        "ROOM-A"
                ),
                null,
                new LoanReceipt(
                        "LIB-9001",
                        new String[]{"BK-300"}
                )
        };

        System.out.println(
                CirculationLedger.processNightlyCirculation(receipts)
        );
    }
}