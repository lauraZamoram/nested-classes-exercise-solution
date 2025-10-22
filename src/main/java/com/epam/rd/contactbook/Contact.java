package com.epam.rd.contactbook;

public class Contact {
    private String contactName;
    private ContactInfo phone;
    private ContactInfo[] emails = new ContactInfo[3];
    private int emailCount = 0;
    private ContactInfo[] socials = new ContactInfo[5];
    private int socialCount = 0;

    public Contact(String contactName) {
        // Implement this method
        this.contactName = contactName;
    }

    private class NameContactInfo implements ContactInfo {
        @Override
        public String getValue() {
            return contactName;
        }

        @Override
        public String getTitle() {
            return "Name";
        }

    }

    public static class Email implements ContactInfo {
        private String email;

        public Email(String email) {
            this.email = email;
        }

        @Override
        public String getValue() {
            return email;
        }

        @Override
        public String getTitle() {
            return "Email";
        }

    }

    public static class Social implements ContactInfo {
        private String title;
        private String value;

        public Social(String title, String value) {
            this.title = title;
            this.value = value;
        }

        @Override
        public String getValue() {
            return this.value;
        }

        @Override
        public String getTitle() {
            return this.title;
        }
    }

    public void rename(String newName) {
        // Implement this method
        if (newName == null || newName.isEmpty()) {
            return; // Do nothing if invalid
        }
        this.contactName = newName;
    }

    public Email addEmail(String localPart, String domain) {
        // Implement this method
        if (emailCount >= 3)
            return null;
        Email email = new Email(localPart + "@" + domain);
        emails[emailCount++] = email;
        return email;
    }

    public Email addEpamEmail(String firstname, String lastname) {
        if (emailCount >= 3)
            return null;
        Email epamEmail = new Email(firstname + "_" + lastname + "@epam.com") {
            @Override
            public String getTitle() {
                return "Epam Email";
            }
        };
        emails[emailCount++] = epamEmail;
        return epamEmail;
    }

    public ContactInfo addPhoneNumber(int code, String number) {
        // Implement this method
        phone = new ContactInfo() {
            @Override
            public String getValue() {
                return "+" + code + " " + number;
            }

            @Override
            public String getTitle() {
                return "Tel";
            }
        };

        return phone;
    }

    public Social addTwitter(String twitterId) {
        // Implement this method
        if (socialCount >= 5)
            return null;
        Social twitter = new Social("Twitter", twitterId);
        socials[socialCount++] = twitter;
        return twitter;
    }

    public Social addInstagram(String instagramId) {
        // Implement this method
        if (socialCount >= 5)
            return null;
        Social instagram = new Social("Instagram", instagramId);
        socials[socialCount++] = instagram;
        return instagram;
    }

    public Social addSocialMedia(String title, String id) {
        // Implement this method
        if (socialCount >= 5)
            return null;
        Social social = new Social(title, id);
        socials[socialCount++] = social;
        return social;
    }

    public ContactInfo[] getInfo() {
        // Implement this method
        int totalSize = 1; 
        if (phone != null)
            totalSize++;
        totalSize += emailCount;
        totalSize += socialCount;

        ContactInfo[] result = new ContactInfo[totalSize];
        int index = 0;

        result[index++] = new NameContactInfo();
        if (phone != null)
            result[index++] = phone;

        for (int i = 0; i < emailCount; i++) {
            result[index++] = emails[i];
        }

        for (int i = 0; i < socialCount; i++) {
            result[index++] = socials[i];
        }

        return result;
    }

}
