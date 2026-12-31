import 'package:flutter/material.dart';

class _InfoListScreen extends StatelessWidget {
  final String title;
  final List<(String, String)> sections;
  const _InfoListScreen({required this.title, required this.sections});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: Text(title)),
      body: ListView.builder(
        padding: const EdgeInsets.all(16),
        itemCount: sections.length,
        itemBuilder: (_, i) => Card(
          margin: const EdgeInsets.only(bottom: 12),
          child: Padding(
            padding: const EdgeInsets.all(16),
            child: Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: [
                Text(sections[i].$1, style: const TextStyle(fontSize: 18, fontWeight: FontWeight.bold, color: Color(0xFF1565C0))),
                const SizedBox(height: 8),
                Text(sections[i].$2, style: const TextStyle(fontSize: 14, height: 1.4)),
              ],
            ),
          ),
        ),
      ),
    );
  }
}

class DisasterGuidesScreen extends StatelessWidget {
  const DisasterGuidesScreen({super.key});
  @override
  Widget build(BuildContext context) => const _InfoListScreen(
        title: 'Disaster Safety Guides',
        sections: [
          ('Floods', '• Move to higher ground early.\n• Avoid floodwater.\n• Keep mobility aids and batteries in waterproof bags.'),
          ('Earthquakes', '• Drop, Cover, and Hold On (or lock wheelchair brakes).\n• Stay away from windows.\n• Expect aftershocks.'),
          ('Cyclones', '• Stay indoors away from glass.\n• Charge medical devices before landfall.\n• Monitor visual & audio alerts.'),
          ('Fires', '• Stay low under smoke and use accessible exits—never elevators.\n• Keep a whistle to signal responders.'),
        ],
      );
}

class SafetyGuidelinesScreen extends StatelessWidget {
  const SafetyGuidelinesScreen({super.key});
  @override
  Widget build(BuildContext context) => const _InfoListScreen(
        title: 'Prevention & Safety Guidelines',
        sections: [
          ('Home & Exit Readiness', '• Keep hallways and ramps clear.\n• Practice two accessible exit routes.'),
          ('72-Hour Go-Bag', '• Pack water, food, flashlight, whistle, first-aid kit, and ID copies.'),
          ('Medical & Power Backup', '• Keep a 7-day medication supply and charged power banks.'),
        ],
      );
}

class EvacuationScreen extends StatelessWidget {
  const EvacuationScreen({super.key});
  @override
  Widget build(BuildContext context) => const _InfoListScreen(
        title: 'Evacuation Instructions',
        sections: [
          ('Step 1: Verify Alert', 'Check official emergency alerts and evacuation orders.'),
          ('Step 2: Grab Go-Bag & Aids', 'Take your go-bag, medications, and mobility/hearing/vision aids.'),
          ('Step 3: Use Accessible Exits', 'Follow pre-planned accessible routes; never use elevators.'),
          ('Step 4: Notify & Check In', 'Message your emergency contact and check in at an accessible shelter.'),
        ],
      );
}

class SheltersScreen extends StatelessWidget {
  const SheltersScreen({super.key});
  @override
  Widget build(BuildContext context) => const _InfoListScreen(
        title: 'Emergency Shelters & Facilities',
        sections: [
          ('Central Community Relief Center', '120 Main St\n• Wheelchair ramps, tactile signage, backup generator, medical aid.'),
          ('Northside High School Gym', '450 Oak Ave\n• Ground-floor entry, sign-language volunteer, hot meals.'),
          ('Eastview Civic Auditorium', '88 Harbor Rd\n• Elevator access, hearing loop, oxygen/CPAP power outlets.'),
        ],
      );
}

class DisabilitySafetyScreen extends StatelessWidget {
  const DisabilitySafetyScreen({super.key});
  @override
  Widget build(BuildContext context) => const _InfoListScreen(
        title: 'Disability Safety Guidance',
        sections: [
          ('Mobility Disabilities', '• Keep manual wheelchair/walker near exit.\n• Pre-identify accessible transport.'),
          ('Deaf & Hard of Hearing', '• Enable visual/vibration alerts.\n• Carry whistle & communication cards.'),
          ('Blind & Low Vision', '• Label supplies with Braille/large print.\n• Keep spare white cane in go-bag.'),
          ('Power-Dependent Medical', '• Register with utility for priority restoration.\n• Keep backup batteries charged.'),
        ],
      );
}

class SafetyTipsScreen extends StatelessWidget {
  const SafetyTipsScreen({super.key});
  @override
  Widget build(BuildContext context) => const _InfoListScreen(
        title: 'Disaster Safety Tips',
        sections: [
          ('Before', '• Know evacuation zones and accessible shelters.\n• Keep devices charged.'),
          ('During', '• Follow official alerts.\n• Avoid power lines and floodwater.'),
          ('After', '• Check for injuries.\n• Let your caregiver know you are safe.'),
        ],
      );
}
