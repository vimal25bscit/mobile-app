import 'package:flutter/material.dart';
import 'package:shared_preferences/shared_preferences.dart';
import 'feature_screens.dart';
import 'info_screens.dart';

class DashboardScreen extends StatefulWidget {
  const DashboardScreen({super.key});

  @override
  State<DashboardScreen> createState() => _DashboardScreenState();
}

class _DashboardScreenState extends State<DashboardScreen> {
  int _progress = 20;

  @override
  void initState() {
    super.initState();
    _loadProgress();
  }

  Future<void> _loadProgress() async {
    final prefs = await SharedPreferences.getInstance();
    var p = 20;
    if ((prefs.getString('profile_name') ?? '').isNotEmpty) p += 30;
    if ((prefs.getString('profile_phone') ?? '').isNotEmpty) p += 20;
    if (prefs.containsKey('need_mobility')) p += 30;
    if (mounted) setState(() => _progress = p);
  }

  void _open(Widget screen) async {
    await Navigator.push(context, MaterialPageRoute(builder: (_) => screen));
    _loadProgress();
  }

  @override
  Widget build(BuildContext context) {
    final items = <(String, IconData, Widget)>[
      ('User Profile', Icons.person, const ProfileScreen()),
      ('Accessibility Assessment', Icons.accessible, const AssessmentScreen()),
      ('Personal Emergency Plan', Icons.assignment, const EmergencyPlanScreen()),
      ('Disaster Safety Guides', Icons.warning_amber, const DisasterGuidesScreen()),
      ('Prevention & Safety Guidelines', Icons.shield, const SafetyGuidelinesScreen()),
      ('Preparedness Checklist', Icons.checklist, const ChecklistScreen(title: 'Preparedness Checklist', prefsPrefix: 'chk_')),
      ('Evacuation Instructions', Icons.directions_run, const EvacuationScreen()),
      ('Emergency Shelters & Facilities', Icons.home_work, const SheltersScreen()),
      ('Emergency Contacts', Icons.contacts, const ContactsScreen()),
      ('Medical Details & Allergies', Icons.medical_information, const MedicalScreen()),
      ('Medicine List & Expiry', Icons.medication, const MedicineScreen()),
      ('Emergency Supplies Checklist', Icons.inventory_2, const ChecklistScreen(title: 'Emergency Supplies', prefsPrefix: 'sup_')),
      ('Disability Safety Guidance', Icons.accessibility_new, const DisabilitySafetyScreen()),
      ('Communication Support', Icons.record_voice_over, const CommunicationScreen()),
      ('Caregiver & Assistance', Icons.support_agent, const CaregiverScreen()),
      ('Disaster Safety Tips', Icons.lightbulb, const SafetyTipsScreen()),
      ('Disaster Awareness Quiz', Icons.quiz, const QuizScreen()),
      ('Preparedness Reminders', Icons.alarm, const RemindersScreen()),
      ('Personalized Evacuation', Icons.fact_check, const PersonalizedEvacScreen()),
    ];

    return Scaffold(
      appBar: AppBar(title: const Text('AbleReady Dashboard')),
      body: ListView(
        padding: const EdgeInsets.all(16),
        children: [
          Card(
            child: Padding(
              padding: const EdgeInsets.all(16),
              child: Column(
                crossAxisAlignment: CrossAxisAlignment.start,
                children: [
                  const Text('Preparedness Progress', style: TextStyle(fontSize: 16, fontWeight: FontWeight.bold)),
                  const SizedBox(height: 10),
                  LinearProgressIndicator(value: _progress / 100),
                  const SizedBox(height: 8),
                  Text('$_progress% complete'),
                ],
              ),
            ),
          ),
          const SizedBox(height: 12),
          Card(
            child: const ListTile(
              leading: Icon(Icons.emergency, color: Colors.red),
              title: Text('Emergency Services: 911 / 112'),
              subtitle: Text('Keep your profile and accessibility needs updated.'),
            ),
          ),
          const SizedBox(height: 12),
          ...items.map((item) => Padding(
                padding: const EdgeInsets.only(bottom: 8),
                child: FilledButton.tonalIcon(
                  onPressed: () => _open(item.$3),
                  icon: Icon(item.$2),
                  label: Align(alignment: Alignment.centerLeft, child: Text(item.$1)),
                ),
              )),
        ],
      ),
    );
  }
}
